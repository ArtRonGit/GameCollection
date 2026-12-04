package gamecollection;

import java.io.IOException;

public class ModelManagerTest
{
    public static void main(String[] args)
        throws IOException, ClassNotFoundException
    {
        GameModelManager manager =
            new GameModelManager("testCollectors.dat");

        if(manager.getNumberOfCollectors() == 0)
        {
            manager.addCollector(new Collector(1, "Artur"));
            manager.addCollector(new Collector(2, "Lukasz"));

            manager.save();
        }

        System.out.println(manager.getNumberOfCollectors());

        for(int i = 0; i < manager.getNumberOfCollectors(); i++)
        {
            System.out.println(
                manager.getCollector(i).getUsername());
        }
    }
}