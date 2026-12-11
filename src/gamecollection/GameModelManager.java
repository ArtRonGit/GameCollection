package gamecollection;

import gamecollection.utils.FileHandler;
import java.util.ArrayList;
import java.io.IOException;
import java.io.File;

public class GameModelManager
{
    private String fileName;
    private ArrayList<Collector> collectors;

    public GameModelManager(String fileName)
        throws IOException,ClassNotFoundException
    {
        this.fileName = fileName;
        this.collectors = new ArrayList<>();
        load();
    }

    public void removeCollector(Collector collector)
    {
        collectors.remove(collector);
    }

    public void addCollector(Collector collector)
    {
        collectors.add(collector);
    }
    public Collector getCollector(int index)
    {
        if(index >= 0 && index < collectors.size())
        {
            return collectors.get(index);
        }
        return null;
    }
    public int getNumberOfCollectors()
    {
        return collectors.size();
    }
    public void save() throws IOException
    {
        FileHandler.writeToBinaryFile(fileName, collectors);
    }

    @SuppressWarnings ("unchecked")
    public void load()
        throws IOException,ClassNotFoundException
    {
    File file = new File(fileName);

    if(file.exists())
    {
        collectors = (ArrayList<Collector>)
            FileHandler.readFromBinaryFile(fileName);
    }



    }

}
