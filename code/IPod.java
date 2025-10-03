package code;

/**
 * IPod class represents an iPod device for music
 * @author Jaden Zhang
 * @version 1.0
 */

public class IPod extends IDevice
{

    private static int number_of_songs_stored;
    private double max_volume_in_decibels;

    /**
     * Constructs an IPod with songs and max volume in decibels
     * @param number_of_songs_stored number of songs stored
     * @param max_volume_in_decibels maximum volume in decibels
     */
    public IPod(int number_of_songs_stored,
                double max_volume_in_decibels)
    {
        super("music");
        this.number_of_songs_stored = number_of_songs_stored;
        this.max_volume_in_decibels = max_volume_in_decibels;
    }

    public int getNumber_of_songs_stored()
    {
        return number_of_songs_stored;
    }

    public void setNumber_of_songs_stored(int  number_of_songs_stored)
    {
        this.number_of_songs_stored = number_of_songs_stored;
    }

    public double getMax_volume_in_decibels()
    {
        return max_volume_in_decibels;
    }

    public void setMax_volume_in_decibels(double max_volume_in_decibels)
    {
        this.max_volume_in_decibels = max_volume_in_decibels;
    }

    @Override
    public void printDetails()
    {
        System.out.println(toString());
    }

    @Override
    public String toString()
    {
        return super.toString() +
                ", Number of songs:" +
                number_of_songs_stored +
                ", max volume:" +
                max_volume_in_decibels;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof IPod))
            return false;
        IPod pod = (IPod) o;
        return number_of_songs_stored == IPod.number_of_songs_stored;
    }

    @Override
    public int hashCode()
    {
        return super.hashCode();
    }
}
