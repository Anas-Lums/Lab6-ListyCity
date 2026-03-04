package com.example.listycity;

/**
 * This is a class that defines a City.
 * It holds the name of the city and the name of the province.
 */
public class City implements Comparable<City> {

    /**
     * The name of the city.
     */
    private String city;

    /**
     * The name of the province where the city is located.
     */
    private String province;

    /**
     * Constructor for creating a City object.
     *
     * @param city     The name of the city
     * @param province The name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the name of the city.
     *
     * @return Return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Gets the name of the province.
     *
     * @return Return the province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city for sorting purposes.
     * It compares the cities lexicographically (alphabetically) by their names.
     *
     * @param city The other city to compare against
     * @return A negative integer, zero, or a positive integer as this city is less than, equal to, or greater than the specified city.
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Compares this city to the specified object. The result is true if and only if
     * the argument is not null and is a City object that has the same name and province.
     *
     * @param o The object to compare this City against
     * @return true if the given object represents a City equivalent to this city, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    /**
     * Returns a hash code value for the city.
     *
     * @return A hash code value for this city
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}