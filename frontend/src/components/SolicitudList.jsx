import React from 'react';
import '../styles/App.css';

const SolicitudList = ({ solicitudes, viewMode }) => {
  if (!solicitudes || solicitudes.length === 0) {
    return (
      <div className="empty-state">
        <p>📭 No hay solicitudes registradas</p>
        <p>Crea una nueva solicitud usando el formulario arriba</p>
      </div>
    );
  }

  const getTipoIcon = (tipo) => {
    switch (tipo) {
      case 'INCIDENTE': return '🚨';
      case 'REQUERIMIENTO': return '📋';
      case 'CONSULTA': return '❓';
      default: return '📄';
    }
  };

  const getPriorityColor = (prioridad) => {
    if (prioridad >= 15) return 'high-priority';
    if (prioridad >= 10) return 'medium-priority';
    if (prioridad >= 5) return 'low-priority';
    return 'very-low-priority';
  };

  const formatFecha = (fechaString) => {
    try {
      const fecha = new Date(fechaString);
      return fecha.toLocaleString('es-ES', {
        year: 'numeric',
        month: 'short',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
      });
    } catch (error) {
      return fechaString;
    }
  };

  return (
    <div className="solicitud-list">
      <div className="list-info">
        <p>
          Mostrando <strong>{solicitudes.length}</strong> solicitudes
          {viewMode === 'ordenadas' && ' ordenadas por prioridad calculada'}
        </p>
      </div>

      <div className="table-container">
        <table className="solicitud-table">
          <thead>
            <tr>
              <th>#</th>
              <th>Tipo</th>
              <th>Usuario</th>
              <th>Prioridad Manual</th>
              <th>Prioridad Calculada</th>
              <th>Fecha Creación</th>
            </tr>
          </thead>
          <tbody>
            {solicitudes.map((solicitud, index) => (
              <tr key={solicitud.id || index}>
                <td className="solicitud-id">{solicitud.id || index + 1}</td>
                <td className="solicitud-tipo">
                  <span className="tipo-icon">
                    {getTipoIcon(solicitud.tipo)}
                  </span>
                  <span className="tipo-text">{solicitud.tipo}</span>
                </td>
                <td className="solicitud-usuario">{solicitud.usuario}</td>
                <td className="solicitud-prioridad-manual">
                  <div className="priority-badge manual">
                    {solicitud.prioridadManual}/5
                  </div>
                </td>
                <td className="solicitud-prioridad-calculada">
                  <div className={`priority-badge calculated ${getPriorityColor(solicitud.prioridadCalculada || 0)}`}>
                    <strong>{solicitud.prioridadCalculada ? solicitud.prioridadCalculada.toFixed(2) : '0.00'}</strong>
                  </div>
                </td>
                <td className="solicitud-fecha">
                  {formatFecha(solicitud.fechaCreacion)}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      {viewMode === 'ordenadas' && (
        <div className="priority-legend">
          <h4>🎯 Leyenda de Prioridades Calculadas:</h4>
          <div className="legend-items">
            <div className="legend-item">
              <span className="legend-color high-priority"></span>
              <span>Alta Prioridad (≥ 15)</span>
            </div>
            <div className="legend-item">
              <span className="legend-color medium-priority"></span>
              <span>Media Prioridad (10-14.99)</span>
            </div>
            <div className="legend-item">
              <span className="legend-color low-priority"></span>
              <span>Baja Prioridad (5-9.99)</span>
            </div>
            <div className="legend-item">
              <span className="legend-color very-low-priority"></span>
              <span>Muy Baja Prioridad (&lt; 5)</span>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default SolicitudList;