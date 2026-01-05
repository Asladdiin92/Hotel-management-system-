package com.hotelmanagement;

import java.util.Date;

/**
 * The Guest class represents a guest in the Hotel Management System.
 * It encapsulates guest information such as ID, name, contact details, and registration date.
 * This class uses encapsulation to protect guest data.
 */
public class Guest {
    // Private fields for encapsulation
    private int guestId;
    private String name;
    private String email;
    private String phone;
    private Date registrationDate;

    /**
     * Default constructor for Guest.
     */
    public Guest() {
        this.guestId = 0;
        this.name = "";
        this.email = "";
        this.phone = "";
        this.registrationDate = new Date();
    }

    /**
     * Parameterized constructor for Guest.
     * @param guestId The unique identifier for the guest.
     * @param name The name of the guest.
     * @param email The email address of the guest.
     * @param phone The phone number of the guest.
     * @param registrationDate The date the guest registered.
     */
    public Guest(int guestId, String name, String email, String phone, Date registrationDate) {
        this.guestId = guestId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.registrationDate = registrationDate;
    }

    /**
     * Gets the guest ID.
     * @return The guest ID.
     */
    public int getGuestId() {
        return guestId;
    }

    /**
     * Sets the guest ID.
     * @param guestId The guest ID to set.
     */
    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    /**
     * Gets the guest name.
     * @return The guest name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the guest name.
     * @param name The guest name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the guest email.
     * @return The guest email.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the guest email.
     * @param email The guest email to set.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the guest phone number.
     * @return The guest phone number.
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the guest phone number.
     * @param phone The guest phone number to set.
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Gets the registration date.
     * @return The registration date.
     */
    public Date getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Sets the registration date.
     * @param registrationDate The registration date to set.
     */
    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * Returns a string representation of the Guest object.
     * @return A string describing the guest.
     */
    @Override
    public String toString() {
        return "Guest{" +
                "guestId=" + guestId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", registrationDate=" + registrationDate +
                '}';
    }
}