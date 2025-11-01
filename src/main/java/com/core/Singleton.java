package com.com.core;

import java.io.Serializable;


    public  class Singleton implements Serializable {
        private static final Singleton INSTANCE = new Singleton();

        private Singleton() {
            if (INSTANCE != null) {
                throw new IllegalStateException("Instance already created");
            }
        }

        public static Singleton getInstance() {
            return INSTANCE;
        }

        // Prevent cloning
        @Override
        protected Object clone() throws CloneNotSupportedException {
            throw new CloneNotSupportedException("Cloning not allowed");
        }

        // Prevent deserialization
        protected Object readResolve() {
            return INSTANCE;
        }
    }
