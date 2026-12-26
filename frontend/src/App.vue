<script setup>
import { ref, onMounted } from 'vue';
import api from './api';

const status = ref('Đang kiểm tra...');
const message = ref('');
const timestamp = ref('');
const error = ref('');
const loading = ref(false);

const checkBackend = async () => {
  loading.value = true;
  error.value = '';
  try {
    const res = await api.get('/health');
    status.value = res.data.status;
    message.value = res.data.message;
    timestamp.value = res.data.timestamp;
  } catch (err) {
    status.value = 'OFFLINE';
    message.value = '';
    error.value = 'Chưa kết nối được Spring Boot (hãy chạy backend ở cổng 8085).';
  } finally {
    loading.value = false;
  }
};

onMounted(checkBackend);
</script>

<template>
  <main class="container">
    <h1>Expense Tracker — Phần 1 (Day 1)</h1>
    <p class="subtitle">Kiểm tra kết nối Vue 3 ↔ Java Spring Boot</p>

    <section class="card">
      <div class="row">
        <span>Trạng thái Backend:</span>
        <strong :class="status === 'UP' ? 'badge-up' : 'badge-down'">
          {{ status }}
        </strong>
      </div>

      <p v-if="message" class="success">{{ message }}</p>
      <p v-if="timestamp" class="time">Server time: {{ timestamp }}</p>
      <p v-if="error" class="error">{{ error }}</p>

      <button @click="checkBackend" :disabled="loading">
        {{ loading ? 'Đang gọi API...' : 'Kiểm tra lại kết nối' }}
      </button>
    </section>
  </main>
</template>

<style scoped>
.container {
  max-width: 600px;
  margin: 60px auto;
  padding: 0 16px;
  font-family: system-ui, -apple-system, sans-serif;
}
.subtitle {
  color: #666;
  margin-bottom: 24px;
}
.card {
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 24px;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
}
.row {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 12px;
}
.badge-up {
  background: #dcfce7;
  color: #166534;
  padding: 4px 10px;
  border-radius: 999px;
  font-size: 0.85rem;
}
.badge-down {
  background: #fee2e2;
  color: #991b1b;
  padding: 4px 10px;
  border-radius: 999px;
  font-size: 0.85rem;
}
.success {
  color: #15803d;
  font-weight: 500;
}
.time {
  color: #64748b;
  font-size: 0.85rem;
}
.error {
  color: #dc2626;
}
button {
  margin-top: 12px;
  padding: 10px 16px;
  border: none;
  border-radius: 8px;
  background: #2563eb;
  color: white;
  font-weight: 500;
  cursor: pointer;
}
button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
</style>
