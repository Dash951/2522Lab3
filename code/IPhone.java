package code;
import java.util.Objects;

/**
 * IPhone class represents an iPhone for talking
 * @author Jaden Zhang
 * @version 1.0
 */

public class IPhone extends IDevice
{
    private double minutesRemaining;
    private String carrier;

    /**
     * Constructs an IPhone
     * @param minutesRemaining Remaining number of minutes remaining on phone plan
     * @param carrier Carrier name
     */
    public IPhone(double minutesRemaining,
                  String carrier)
    {
        super("talking");
        this.minutesRemaining = minutesRemaining;
        this.carrier = carrier;
    }

    public double getMinutesRemaining()
    {
        return minutesRemaining;
    }

    public void setMinutesRemaining(double minutesRemaining)
    {
        this.minutesRemaining = minutesRemaining;
    }

    public String getCarrier()
    {
        return carrier;
    }

    public void setCarrier(String carrier)
    {
        this.carrier = carrier;
    }

    @Override
    public void printDetails()
    {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Minutes Remaining: " +
                minutesRemaining +
                ", Carrier: " +
                carrier;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof IPhone))
            return false;
        IPhone iPhone = (IPhone) o;
        return Double.compare(iPhone.minutesRemaining,
                minutesRemaining) == 0;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(minutesRemaining);
    }
}
