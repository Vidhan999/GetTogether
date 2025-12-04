package com.example.hangout.dto;




import lombok.Data;

import java.util.List;

    @Data
    public class SignupRequest {
        private String username;
        private String email;
        private String password;
        private String location;
        private List<Long> interests; // interest ids

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public List<Long> getInterests() {
            return interests;
        }

        public void setInterests(List<Long> interests) {
            this.interests = interests;
        }
    }


