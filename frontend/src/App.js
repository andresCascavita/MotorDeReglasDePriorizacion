import React, { useState, useEffect } from 'react';
import './styles/App.css';
import SolicitudForm from './components/SolicitudForm';
import SolicitudList from './components/SolicitudList';
import { getSolicitudes, createSolicitud, getSolicitudesOrdenadas } from './services/api';

function App() {
  const [solicitudes, setSolicitudes] = useState([]);
  const [loading, setLoading] = useState(false);
  const [viewMode, setViewMode] = useState('ordenadas');

  useEffect(() => {
    cargarSolicitudes();
  }, [viewMode]);

  const cargarSolicitudes = async () => {
    setLoading(true);
    try {
      let data;
      if (viewMode === 'ordenadas') {
        data = await getSolicitudesOrdenadas();
      } else {
        data = await getSolicitudes();
      }
      setSolicitudes(data);
    } catch (error) {
      console.error('Error cargando solicitudes:', error);
      alert('Error al cargar las solicitudes. ¿El backend está corriendo en http://localhost:8080?');
    } finally {
      setLoading(false);
    }
  };

  const handleCrearSolicitud = async (nuevaSolicitud) => {
    try {
      await createSolicitud(nuevaSolicitud);
      cargarSolicitudes();
      alert('✅ Solicitud creada exitosamente');
    } catch (error) {
      console.error('Error creando solicitud:', error);
      alert('❌ Error al crear la solicitud');
    }
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>🏢 Sistema de Gestión de Solicitudes</h1>
        <p>Motor de Reglas de Priorización</p>
      </header>

      <main className="App-main">
        <div className="container">
          <section className="form-section">
            <h2>➕ Crear Nueva Solicitud</h2>
            <SolicitudForm onCreate={handleCrearSolicitud} />
          </section>

          <section className="list-section">
            <div className="list-header">
              <h2>
                {viewMode === 'ordenadas' 
                  ? '📋 Lista Ordenada por Prioridad' 
                  : '📋 Lista Completa de Solicitudes'}
              </h2>
              
              <div className="view-controls">
                <button 
                  className={`view-btn ${viewMode === 'ordenadas' ? 'active' : ''}`}
                  onClick={() => setViewMode('ordenadas')}
                >
                  🏆 Ordenadas por Prioridad
                </button>
                <button 
                  className={`view-btn ${viewMode === 'todas' ? 'active' : ''}`}
                  onClick={() => setViewMode('todas')}
                >
                  📄 Ver Todas
                </button>
                <button 
                  className="refresh-btn"
                  onClick={cargarSolicitudes}
                  disabled={loading}
                >
                  🔄 {loading ? 'Cargando...' : 'Actualizar'}
                </button>
              </div>
            </div>

            {loading ? (
              <div className="loading">⏳ Cargando solicitudes...</div>
            ) : (
              <SolicitudList solicitudes={solicitudes} viewMode={viewMode} />
            )}
          </section>
        </div>
      </main>

      <footer className="App-footer">
        <p>Motor de Reglas de Priorización - Demo Técnico</p>
        <p>
          <strong>Prioridad Calculada = Prioridad Manual × Factor Tipo × Factor Antigüedad</strong><br/>
          (Factor Tipo: Incidente×3.0, Requerimiento×1.5, Consulta×1.0 | Antigüedad: +10% por hora)
        </p>
      </footer>
    </div>
  );
}

export default App;