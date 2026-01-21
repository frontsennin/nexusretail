import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="min-h-screen bg-gradient-to-br from-primary-50 to-primary-100">
      <nav class="bg-white shadow-sm">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div class="flex justify-between h-16 items-center">
            <div class="flex items-center">
              <h1 class="text-2xl font-bold text-primary-600">🕸️ Nexus Retail</h1>
            </div>
            <div class="flex items-center space-x-4">
              <span class="text-sm text-gray-600">Dashboard</span>
            </div>
          </div>
        </div>
      </nav>

      <main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div class="mb-8">
          <h2 class="text-3xl font-bold text-gray-900 mb-2">Bem-vindo ao Nexus Retail</h2>
          <p class="text-gray-600">Sistema de automação de WhatsApp com IA para lojistas</p>
        </div>

        <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
          <div class="card">
            <h3 class="text-lg font-semibold mb-2">📊 Mensagens</h3>
            <p class="text-3xl font-bold text-primary-600">0</p>
            <p class="text-sm text-gray-500 mt-2">Total de mensagens processadas</p>
          </div>

          <div class="card">
            <h3 class="text-lg font-semibold mb-2">🏪 Lojas</h3>
            <p class="text-3xl font-bold text-primary-600">0</p>
            <p class="text-sm text-gray-500 mt-2">Lojas cadastradas</p>
          </div>

          <div class="card">
            <h3 class="text-lg font-semibold mb-2">👥 Clientes</h3>
            <p class="text-3xl font-bold text-primary-600">0</p>
            <p class="text-sm text-gray-500 mt-2">Clientes únicos</p>
          </div>
        </div>

        <div class="mt-8 card">
          <h3 class="text-lg font-semibold mb-4">🚀 Status do Sistema</h3>
          <div class="space-y-2">
            <div class="flex items-center justify-between">
              <span class="text-gray-700">Webhook da Meta</span>
              <span class="px-3 py-1 bg-green-100 text-green-800 rounded-full text-sm">Ativo</span>
            </div>
            <div class="flex items-center justify-between">
              <span class="text-gray-700">Banco de Dados</span>
              <span class="px-3 py-1 bg-green-100 text-green-800 rounded-full text-sm">Conectado</span>
            </div>
            <div class="flex items-center justify-between">
              <span class="text-gray-700">IA Engine</span>
              <span class="px-3 py-1 bg-yellow-100 text-yellow-800 rounded-full text-sm">Em desenvolvimento</span>
            </div>
          </div>
        </div>
      </main>
    </div>
  `,
  styles: []
})
export class AppComponent {
  title = 'nexus-frontend';
}

