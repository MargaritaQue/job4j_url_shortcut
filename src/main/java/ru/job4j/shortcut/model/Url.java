package ru.job4j.shortcut.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "urls")
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "url", nullable = false)
    private String url;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Column(name = "total", nullable = false)
    private Long total = 0L;

    @ManyToOne
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;
}
