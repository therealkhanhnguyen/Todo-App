import {Component, OnInit} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {Todo} from './Todo';
import {HttpClient} from '@angular/common/http';


const API_BASE = 'http://localhost:8080/api/todos';
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit{
  // ---------- UI state ----------
  todos: Todo[] = [];
  loading = false;
  error: String | null = null;

  // bound to the input box
  newTitle = ''

  constructor(private http: HttpClient) {}

 // load data once when the component mounts
  ngOnInit(): void {
    this.loadTodos();
  }

  // GET /api/todos
  private loadTodos() {
    this.loading = true;
    this.error = null;

    this.http.get<Todo[]>(API_BASE).subscribe({
      next: (list) => {
        this.todos = list;
        this.loading = false;
      },
      error: (err) => {
        console.error("err");
        this.error = "Failed to load todos "
        this.loading = false;
      }
    });
  }

  // POST

  createTodo(event: Event): void {
    event.preventDefault(); // stop the <form> from doing a full page reload

    const title = this.newTitle.trim();
    if(!title) return;

    this.http.post<Todo>(API_BASE, {title, done:false}).subscribe({
      // SUCCESS: server saved it and returned the new Todo (with generated id)
      next: (created) => {
        // immutably add the new item to the top of the list (triggers UI update)
        this.todos = [created, ...this.todos];
        // clear the input box
        this.newTitle = '';
      },
      error: (err)=>{
        console.error(err);
        this.error="Failed to add todo"
      }
    });
  }
  // PUT
  // toggleDonePut(t : Todo):void{
  //   const body = {title: t.title, done: !t.done};
  //   this.http.put<Todo>(`${API_BASE}/${t.id}`, body).subscribe({
  //     next: (updated) => {
  //       this.todos = this.todos.map(x => x.id === updated.id ? updated : x);
  //     },
  //     error: (err)=> {
  //       console.error(err);
  //       this.error = "Failed to update todo";
  //     }
  //   })
  // }

  toggleDonePatch(t: Todo): void {
    this.http.patch<Todo>(`${API_BASE}/${t.id}/done?done=${!t.done}`, {})
      .subscribe({
        next: (updated) => {
          this.todos = this.todos.map(x => x.id === updated.id ? updated : x);
        },
        error: (err) => {
          console.error(err);
          this.error = 'Failed to update todo';
        }
      });
  }

  // DELETE
  remove(t : Todo): void {
    this.http.delete<void>(`${API_BASE}/${t.id}`).subscribe({
      next: () => {
        this.todos = this.todos.filter(x => x.id !== t.id );
      },
      error: (err) => {
        console.error(err);
        this.error = 'Failed to delete todo';
      }
    });
  }

}
