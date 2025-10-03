package code;
import java.util.Objects;

/**
 * IPad class represents an iPad for learning
 * @author Jaden Zhang
 * @version 1.0
 */

public class IPad extends IDevice
{
    private boolean hasCase;
    private String osVersion;

    /**
     * Constructs an IPad
     * @param hasCase whether the ipad has a case
     * @param osVersion operating system version
     */
    public IPad(boolean hasCase,
                String osVersion)
    {
        super("learning");
        this.hasCase = hasCase;
        this.osVersion = osVersion;
    }

    public boolean isHasCase()
    {
        return hasCase;
    }

    public void setHasCase(boolean hasCase)
    {
        this.hasCase = hasCase;
    }

    public String getOsVersion()
    {
        return osVersion;
    }

    public void setOsVersion(String osVersion)
    {
        this.osVersion = osVersion;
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
                ", Has Case: " +
                hasCase +
                ", OS Version: " +
                osVersion;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof IPad))
            return false;
        IPad ipad = (IPad) o;
        return osVersion.equals(ipad.osVersion);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(osVersion);
    }
}
