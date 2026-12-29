import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { finalize } from 'rxjs';
import { ApiService } from '../services/api.service';

interface Message {
  from: 'user' | 'agent';
  text: string;
}

@Component({
  selector: 'app-chat',
  imports: [FormsModule],
  template: `
    <h2>Ask the agent</h2>
    <p class="hint">
      e.g. "Which products are low on stock?" or "What is the total of Imane's bill?"
    </p>
    <div class="messages">
      @for (m of messages(); track $index) {
        <div class="message" [class.user]="m.from === 'user'">{{ m.text }}</div>
      }
      @if (loading()) {
        <div class="message">…</div>
      }
    </div>
    <form (ngSubmit)="send()">
      <input
        name="question"
        [(ngModel)]="question"
        placeholder="Your question"
        autocomplete="off"
      />
      <button type="submit" [disabled]="loading() || !question.trim()">Send</button>
    </form>
  `,
})
export class ChatPage {
  protected readonly messages = signal<Message[]>([]);
  protected readonly loading = signal(false);
  protected question = '';
  // One conversation (agent memory) per page load
  private readonly conversationId = 'web-' + crypto.randomUUID();
  private readonly api = inject(ApiService);

  protected send(): void {
    const text = this.question.trim();
    if (!text) return;
    this.messages.update((list) => [...list, { from: 'user', text }]);
    this.question = '';
    this.loading.set(true);
    this.api
      .chat(this.conversationId, text)
      .pipe(finalize(() => this.loading.set(false)))
      .subscribe({
        next: (res) =>
          this.messages.update((list) => [...list, { from: 'agent', text: res.answer }]),
        error: () =>
          this.messages.update((list) => [
            ...list,
            {
              from: 'agent',
              text: 'The agent is unreachable (is ai-agent running with OPENAI_API_KEY?)',
            },
          ]),
      });
  }
}
