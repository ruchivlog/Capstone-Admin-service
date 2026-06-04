package com.capstone.adminservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.capstone.adminservice.entity.Song;

public interface SongRepository
        extends JpaRepository<Song, Long> {
}