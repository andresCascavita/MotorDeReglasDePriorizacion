import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/solicitudes';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const getSolicitudes = async () => {
  const response = await api.get('/');
  console.log(response.data)
  return response.data;
};

export const getSolicitudesOrdenadas = async () => {
  const response = await api.get('/ordenadas');
  console.log(response.data)
  return response.data;
};

export const createSolicitud = async (solicitud) => {
  const response = await api.post('/', solicitud);
  return response.data;
};

export default api;