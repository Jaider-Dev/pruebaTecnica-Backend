# Modelo Entidad-Relación (MER)



```mermaid
erDiagram
    TIPO_DOCUMENTO {
        int id PK
        varchar descripcion
    }
    
    TIPO_DANE {
        int id PK
        varchar descripcion
    }
    
    DANE {
        int id PK
        varchar descripcion
        int id_tipodane FK
    }
    
    GRADO {
        int id PK
        varchar descripcion
    }
    
    DOCENTE {
        int id PK
        int id_tipodocumento FK
        varchar numerodocumento
        varchar nombres
        varchar apellidos
        varchar fecha_nacimiento
        int asig_dictadas
        varchar grado_escolaridad
        int id_gradoresponsable FK
        varchar email
        varchar fijo
        varchar celular
    }
    
    ASIGNATURA {
        int id PK
        varchar descripcion
        int id_docente FK
    }
    
    ESTUDIANTE {
        int id PK
        int id_tipodocumento FK
        varchar numerodocumento
        varchar nombre
        varchar apellidos
        varchar fecha_nacimiento
        int id_grado FK
        int id_dane FK
        varchar direccion
        varchar email
        varchar fijo
        varchar celular
    }
    
    ESTUDIANTE_ASIGNATURA {
        int id_estudiante PK, FK
        int id_asignatura PK, FK
        double nota
        int periodo
    }

    %% Relaciones
    TIPO_DOCUMENTO ||--o{ DOCENTE : "tiene"
    TIPO_DOCUMENTO ||--o{ ESTUDIANTE : "tiene"
    
    TIPO_DANE ||--o{ DANE : "clasifica"
    
    GRADO ||--o{ DOCENTE : "responsable_de"
    GRADO ||--o{ ESTUDIANTE : "matriculado_en"
    
    DANE ||--o{ ESTUDIANTE : "reside_en"
    
    DOCENTE ||--o{ ASIGNATURA : "dicta"
    
    ESTUDIANTE ||--o{ ESTUDIANTE_ASIGNATURA : "cursa"
    ASIGNATURA ||--o{ ESTUDIANTE_ASIGNATURA : "es_cursada_por"
```
