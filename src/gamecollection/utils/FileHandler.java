
package gamecollection.utils;

import java.io.*;

public class FileHandler
{
    // SAVE OBJECT TO FILE
    public static void writeToBinaryFile(String fileName, Object obj)
        throws IOException
    {
        try(ObjectOutputStream objectOut =
            new ObjectOutputStream(new FileOutputStream(fileName)))
        {
            objectOut.writeObject(obj);
        }
    }

    // LOAD OBJECT FROM FILE
    public static Object readFromBinaryFile(String fileName)
        throws IOException, ClassNotFoundException
    {
        try(ObjectInputStream objectIn =
            new ObjectInputStream(new FileInputStream(fileName)))
        {
            return objectIn.readObject();
        }
    }
}
