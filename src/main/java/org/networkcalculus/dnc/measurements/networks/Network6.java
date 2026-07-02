package org.networkcalculus.dnc.measurements.networks;
import java.util.LinkedList;

import org.networkcalculus.dnc.AnalysisConfig.Multiplexing;
import org.networkcalculus.dnc.network.server_graph.Server;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;
import org.networkcalculus.dnc.network.server_graph.ServerGraphFactory;

//uses random_ff_6
public class Network6 implements ServerGraphFactory {
    public ServerGraph sg;


    public void createServers1( ServerGraph sg, Server[] servers ) throws Exception {
        servers[12] = sg.addServer( "s12", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.92}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[14] = sg.addServer( "s14", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.33}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[9] = sg.addServer( "s9", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.97}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[0] = sg.addServer( "s0", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.12}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[4] = sg.addServer( "s4", NetworkParser.parseOldCurve( "SC{(0.0,0.0),4.96}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[3] = sg.addServer( "s3", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.31}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[2] = sg.addServer( "s2", NetworkParser.parseOldCurve( "SC{(0.0,0.0),13.14}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[5] = sg.addServer( "s5", NetworkParser.parseOldCurve( "SC{(0.0,0.0),11.82}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[17] = sg.addServer( "s17", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.12}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[8] = sg.addServer( "s8", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.69}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[13] = sg.addServer( "s13", NetworkParser.parseOldCurve( "SC{(0.0,0.0),2.42}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[16] = sg.addServer( "s16", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.27}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[15] = sg.addServer( "s15", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.37}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[7] = sg.addServer( "s7", NetworkParser.parseOldCurve( "SC{(0.0,0.0),8.18}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[11] = sg.addServer( "s11", NetworkParser.parseOldCurve( "SC{(0.0,0.0),17.30}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[10] = sg.addServer( "s10", NetworkParser.parseOldCurve( "SC{(0.0,0.0),8.65}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[1] = sg.addServer( "s1", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.89}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[6] = sg.addServer( "s6", NetworkParser.parseOldCurve( "SC{(0.0,0.0),1.69}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
    }

    public void createTurns1( ServerGraph sg, Server[] servers ) throws Exception {
        sg.addTurn( "t0", servers[13], servers[3] );
        sg.addTurn( "t13", servers[8], servers[2] );
        sg.addTurn( "t18", servers[17], servers[1] );
        sg.addTurn( "t5", servers[12], servers[14] );
        sg.addTurn( "t17", servers[0], servers[8] );
        sg.addTurn( "t19", servers[2], servers[16] );
        sg.addTurn( "t14", servers[1], servers[7] );
        sg.addTurn( "t16", servers[0], servers[7] );
        sg.addTurn( "t2", servers[11], servers[3] );
        sg.addTurn( "t3", servers[11], servers[4] );
        sg.addTurn( "t7", servers[7], servers[5] );
        sg.addTurn( "t4", servers[5], servers[10] );
        sg.addTurn( "t15", servers[1], servers[9] );
        sg.addTurn( "t10", servers[10], servers[15] );
        sg.addTurn( "t6", servers[7], servers[4] );
        sg.addTurn( "t11", servers[14], servers[11] );
        sg.addTurn( "t12", servers[6], servers[17] );
        sg.addTurn( "t1", servers[13], servers[5] );
        sg.addTurn( "t9", servers[3], servers[9] );
        sg.addTurn( "t8", servers[3], servers[8] );
    }

    public void createFlows1( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f26", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f7", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[4] );
        sg.addFlow( "f15", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[2] );
        sg.addFlow( "f19", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f12", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f23", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f16", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f3", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f24", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f0", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f10", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f21", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f11", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f25", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[2] );
        sg.addFlow( "f22", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f17", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f8", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f20", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f5", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f18", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f4", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[4] );
        sg.addFlow( "f1", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[4] );
        sg.addFlow( "f13", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f6", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f14", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[5] );
        sg.addFlow( "f2", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        sg.addFlow( "f9", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public Network6() {
        sg = createServerGraph();
    }

    public ServerGraph createServerGraph() {
        Server[] servers = new Server[18];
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
