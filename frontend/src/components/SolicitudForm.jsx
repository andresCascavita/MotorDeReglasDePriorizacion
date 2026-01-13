import React, { useState } from 'react';
import '../styles/App.css';

const SolicitudForm = ({ onCreate }) => {
  const [formData, setFormData] = useState({
    tipo: 'CONSULTA',
    prioridadManual: 3,
    usuario: ''
  });

  const [errors, setErrors] = useState({});

  const tiposSolicitud = [
    { value: 'INCIDENTE', label: '🚨 Incidente (x3 prioridad)' },
    { value: 'REQUERIMIENTO', label: '📋 Requerimiento (x1.5 prioridad)' },
    { value: 'CONSULTA', label: '❓ Consulta (x1 prioridad)' }
  ];

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: name === 'prioridadManual' ? parseInt(value) : value
    }));
    
    if (errors[name]) {
      setErrors(prev => ({ ...prev, [name]: '' }));
    }
  };

  const validateForm = () => {
    const newErrors = {};
    
    if (!formData.usuario.trim()) {
      newErrors.usuario = 'El usuario es requerido';
    }
    
    if (formData.prioridadManual < 1 || formData.prioridadManual > 5) {
      newErrors.prioridadManual = 'La prioridad debe ser entre 1 y 5';
    }
    
    return newErrors;
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    
    const validationErrors = validateForm();
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      return;
    }
    
    onCreate(formData);
    
    setFormData({
      tipo: 'CONSULTA',
      prioridadManual: 3,
      usuario: ''
    });
    setErrors({});
  };

  return (
    <form onSubmit={handleSubmit} className="solicitud-form">
      <div className="form-group">
        <label htmlFor="tipo">Tipo de Solicitud:</label>
        <select
          id="tipo"
          name="tipo"
          value={formData.tipo}
          onChange={handleChange}
          className="form-control"
        >
          {tiposSolicitud.map(tipo => (
            <option key={tipo.value} value={tipo.value}>
              {tipo.label}
            </option>
          ))}
        </select>
        <small className="form-help">
          Factor de prioridad indicado entre paréntesis
        </small>
      </div>

      <div className="form-group">
        <label htmlFor="prioridadManual">Prioridad Manual (1-5):</label>
        <div className="priority-slider">
          <input
            type="range"
            id="prioridadManual"
            name="prioridadManual"
            min="1"
            max="5"
            value={formData.prioridadManual}
            onChange={handleChange}
            className="slider"
          />
          <div className="priority-labels">
            <span>1 (Baja)</span>
            <span className="priority-value">{formData.prioridadManual}</span>
            <span>5 (Alta)</span>
          </div>
        </div>
        {errors.prioridadManual && (
          <div className="error">{errors.prioridadManual}</div>
        )}
      </div>

      <div className="form-group">
        <label htmlFor="usuario">Usuario:</label>
        <input
          type="text"
          id="usuario"
          name="usuario"
          value={formData.usuario}
          onChange={handleChange}
          placeholder="Ingrese el nombre del usuario"
          className={`form-control ${errors.usuario ? 'error' : ''}`}
        />
        {errors.usuario && (
          <div className="error">{errors.usuario}</div>
        )}
      </div>

      <div className="form-summary">
        <h4>📊 Resumen de la Solicitud:</h4>
        <ul>
          <li><strong>Tipo:</strong> {formData.tipo}</li>
          <li><strong>Prioridad Manual:</strong> {formData.prioridadManual}/5</li>
          <li><strong>Usuario:</strong> {formData.usuario || 'No especificado'}</li>
          <li><strong>Fecha de Creación:</strong> Se asignará automáticamente</li>
          <li><strong>Prioridad Calculada:</strong> Se calculará automáticamente</li>
        </ul>
      </div>

      <button type="submit" className="submit-btn">
        🚀 Crear Solicitud
      </button>
    </form>
  );
};

export default SolicitudForm;