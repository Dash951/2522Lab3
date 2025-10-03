package code;

/**
 * The IDevice class is the abstract parent class representing an apple device
 * @Author Jaden Zhang
 * @Version 1.0
 */

public abstract class IDevice
{
    private final String purpose;

    /**
     * Constructs an IDevice
     * @param purpose
     */
    public IDevice(String purpose)
    {
        this.purpose = purpose;
    }

    /**
     * Returns the purpose of the iDevice
     * @return the purpose as a string
     */
    public String getPurpose()
    {
        return purpose;
    }

    /**
     * Abstract method for printing details of the child class
     */
    public abstract void printDetails();

    /**
     * Returns a string containing this device's purpose
     * @return a string representation of this device
     */
    @Override
    public String toString()
    {
        return purpose;
    }
}
