package com.example.service;

import com.example.repository.ReservationRepository;

import javax.persistence.EntityManager;

public class ReservationServiceImpl extends ReservationService {
    public ReservationServiceImpl(EntityManager em, ReservationRepository reservationRepository) {
    }
}
