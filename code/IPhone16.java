package code;
import java.util.Objects;

/**
 * IPhone16 class represents the iphone16, a subclass of IPhone with extra features
 * @author Jaden Zhang
 * @version 1.0
 */

public class IPhone16 extends IPhone
{
    private boolean highResCamera;
    private int memoryGB;

    /**
     * Constructs an Iphone16
     * @param minutesRemaining Number of minutes remaining on phone plan
     * @param carrier Carrier Name
     * @param highResCamera Whether it has a high resolution camera
     * @param memoryGB Memory in GB
     */
    public IPhone16(double minutesRemaining,
                    String carrier,
                    boolean highResCamera,
                    int memoryGB)
    {
        super(minutesRemaining,
                carrier);
        this.highResCamera = highResCamera;
        this.memoryGB = memoryGB;
    }

    public boolean isHighResCamera()
    {
        return highResCamera;
    }

    public void setHighResCamera(boolean highResCamera)
    {
        this.highResCamera = highResCamera;
    }

    public int getMemoryGB()
    {
        return memoryGB;
    }

    public void setMemoryGB(int memoryGB)
    {
        this.memoryGB = memoryGB;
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
                ", High-Res Camera: " +
                highResCamera +
                ", Memory: " +
                memoryGB +
                "GB";
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof IPhone16))
            return false;
        IPhone16 that = (IPhone16) o;
        return Double.compare(that.getMinutesRemaining(),
                getMinutesRemaining()) == 0 &&
                highResCamera == that.highResCamera;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(getMinutesRemaining(), highResCamera);
    }
}
