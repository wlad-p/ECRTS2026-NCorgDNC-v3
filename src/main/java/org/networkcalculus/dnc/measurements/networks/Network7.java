package org.networkcalculus.dnc.measurements.networks;
import java.util.LinkedList;

import org.networkcalculus.dnc.AnalysisConfig.Multiplexing;
import org.networkcalculus.dnc.network.server_graph.Server;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;
import org.networkcalculus.dnc.network.server_graph.ServerGraphFactory;

//uses random_ff_7
public class Network7 implements ServerGraphFactory {
    public ServerGraph sg;
    

    public void createServers1( ServerGraph sg, Server[] servers ) throws Exception {
        servers[0] = sg.addServer( "s0", NetworkParser.parseOldCurve( "SC{(0.0,0.0),1.01}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[1] = sg.addServer( "s1", NetworkParser.parseOldCurve( "SC{(0.0,0.0),4.71}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[4] = sg.addServer( "s4", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.29}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[2] = sg.addServer( "s2", NetworkParser.parseOldCurve( "SC{(0.0,0.0),0.0}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[3] = sg.addServer( "s3", NetworkParser.parseOldCurve( "SC{(0.0,0.0),0.0}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[5] = sg.addServer( "s5", NetworkParser.parseOldCurve( "SC{(0.0,0.0),0.0}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
    }

    public void createTurns1( ServerGraph sg, Server[] servers ) throws Exception {
        sg.addTurn( "t0", servers[5], servers[3] );
        sg.addTurn( "t1", servers[1], servers[4] );
        sg.addTurn( "t3", servers[0], servers[1] );
        sg.addTurn( "t2", servers[3], servers[2] );
    }

    public void createFlows1( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[4] );
        sg.addFlow( "f0", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        sg.addFlow( "f1", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f3", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[4] );
        sg.addFlow( "f2", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public Network7() {
        sg = createServerGraph();
    }

    public ServerGraph createServerGraph() {
        Server[] servers = new Server[6];
        sg = new ServerGraph();
        try{
            createServers1( sg, servers );
            createTurns1( sg, servers );
            createFlows1( sg, servers );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sg;
    }

    public ServerGraph getServerGraph() {
        return sg;
    }

    public void reinitializeCurves() {
        sg = createServerGraph();
    }
}
