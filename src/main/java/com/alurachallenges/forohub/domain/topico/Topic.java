package com.alurachallenges.forohub.domain.topico;

import com.alurachallenges.forohub.domain.curso.Course;
import com.alurachallenges.forohub.domain.usuario.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "topico", uniqueConstraints = {
                @UniqueConstraint(columnNames = { "titulo", "mensaje" })
})
public class Topic {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "titulo", nullable = false)
        private String titulo;

        @Column(name = "mensaje", nullable = false, columnDefinition = "TEXT")
        private String mensaje;

        @Column(name = "fecha_creacion", nullable = false)
        private LocalDateTime fechaCreacion;

        @Column(nullable = false)
        private String estado;

        @ManyToOne
        @JoinColumn(name = "autor_id", nullable = false)
        private User autor;

        @ManyToOne
        @JoinColumn(name = "curso_id", nullable = false)
        private Course curso;

        public Topic() {
        }

        public Topic(Long id, String titulo, String mensaje, LocalDateTime fechaCreacion, String estado, User autor,
                        Course curso) {
                this.id = id;
                this.titulo = titulo;
                this.mensaje = mensaje;
                this.fechaCreacion = fechaCreacion;
                this.estado = estado;
                this.autor = autor;
                this.curso = curso;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getTitulo() {
                return titulo;
        }

        public void setTitulo(String titulo) {
                this.titulo = titulo;
        }

        public String getMensaje() {
                return mensaje;
        }

        public void setMensaje(String mensaje) {
                this.mensaje = mensaje;
        }

        public LocalDateTime getFechaCreacion() {
                return fechaCreacion;
        }

        public void setFechaCreacion(LocalDateTime fechaCreacion) {
                this.fechaCreacion = fechaCreacion;
        }

        public String getEstado() {
                return estado;
        }

        public void setEstado(String estado) {
                this.estado = estado;
        }

        public User getAutor() {
                return autor;
        }

        public void setAutor(User autor) {
                this.autor = autor;
        }

        public Course getCurso() {
                return curso;
        }

        public void setCurso(Course curso) {
                this.curso = curso;
        }

        @Override
        public boolean equals(Object o) {
                if (this == o)
                        return true;
                if (o == null || getClass() != o.getClass())
                        return false;
                Topic topic = (Topic) o;
                return Objects.equals(id, topic.id);
        }

        @Override
        public int hashCode() {
                return Objects.hash(id);
        }
}
