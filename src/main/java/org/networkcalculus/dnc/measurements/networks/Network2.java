package org.networkcalculus.dnc.measurements.networks;

import java.util.LinkedList;

import org.networkcalculus.dnc.AnalysisConfig.Multiplexing;
//import org.networkcalculus.dnc.curves.Curve;
//import org.networkcalculus.dnc.curves.CurveFactory_Affine;
import org.networkcalculus.dnc.network.server_graph.Server;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;
import org.networkcalculus.dnc.network.server_graph.ServerGraphFactory;

public class Network2 implements ServerGraphFactory {
    public ServerGraph sg;


    public void createServers1( ServerGraph sg, Server[] servers ) throws Exception {
        servers[1] = sg.addServer( "s1", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.96}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[19] = sg.addServer( "s19", NetworkParser.parseOldCurve( "SC{(0.0,0.0),14.41}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[14] = sg.addServer( "s14", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.38}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[6] = sg.addServer( "s6", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.37}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[7] = sg.addServer( "s7", NetworkParser.parseOldCurve( "SC{(0.0,0.0),2.748}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[12] = sg.addServer( "s12", NetworkParser.parseOldCurve( "SC{(0.0,0.0),9.55}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[8] = sg.addServer( "s8", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.11}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[17] = sg.addServer( "s17", NetworkParser.parseOldCurve( "SC{(0.0,0.0),13.94}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[2] = sg.addServer( "s2", NetworkParser.parseOldCurve( "SC{(0.0,0.0),2.081}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[9] = sg.addServer( "s9", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.58}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[3] = sg.addServer( "s3", NetworkParser.parseOldCurve( "SC{(0.0,0.0),2.75}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[4] = sg.addServer( "s4", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.959}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[10] = sg.addServer( "s10", NetworkParser.parseOldCurve( "SC{(0.0,0.0),8.84}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[11] = sg.addServer( "s11", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.80}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[15] = sg.addServer( "s15", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.33}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[16] = sg.addServer( "s16", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.17}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[0] = sg.addServer( "s0", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.186}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[13] = sg.addServer( "s13", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.39}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[18] = sg.addServer( "s18", NetworkParser.parseOldCurve( "SC{(0.0,0.0),6.81}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[5] = sg.addServer( "s5", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.163}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
    }

    public void createTurns1( ServerGraph sg, Server[] servers ) throws Exception {
        sg.addTurn( "t1", servers[1], servers[10] );
        sg.addTurn( "t28", servers[10], servers[17] );
        sg.addTurn( "t17", servers[0], servers[13] );
        sg.addTurn( "t4", servers[17], servers[13] );
        sg.addTurn( "t10", servers[15], servers[12] );
        sg.addTurn( "t29", servers[10], servers[18] );
        sg.addTurn( "t15", servers[4], servers[19] );
        sg.addTurn( "t26", servers[19], servers[8] );
        sg.addTurn( "t3", servers[17], servers[11] );
        sg.addTurn( "t16", servers[0], servers[12] );
        sg.addTurn( "t12", servers[7], servers[15] );
        sg.addTurn( "t5", servers[12], servers[18] );
        sg.addTurn( "t25", servers[3], servers[5] );
        sg.addTurn( "t6", servers[12], servers[19] );
        sg.addTurn( "t27", servers[19], servers[9] );
        sg.addTurn( "t7", servers[13], servers[14] );
        sg.addTurn( "t14", servers[4], servers[17] );
        sg.addTurn( "t20", servers[8], servers[6] );
        sg.addTurn( "t22", servers[2], servers[16] );
        sg.addTurn( "t19", servers[5], servers[10] );
        sg.addTurn( "t11", servers[7], servers[14] );
        sg.addTurn( "t8", servers[13], servers[16] );
        sg.addTurn( "t0", servers[1], servers[8] );
        sg.addTurn( "t9", servers[15], servers[11] );
        sg.addTurn( "t18", servers[5], servers[9] );
        sg.addTurn( "t21", servers[2], servers[15] );
    }

    public void createFlows1( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();

        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f2", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f23", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[6] );
        sg.addFlow( "f14", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f4", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f10", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f16", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f26", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f27", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f6", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f31", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f8", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f21", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        sg.addFlow( "f19", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        sg.addFlow( "f28", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f9", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[12] );
        sg.addFlow( "f5", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f7", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f30", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f17", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f0", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[6] );
        sg.addFlow( "f15", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f29", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f22", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f1", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f3", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f13", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f20", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f12", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f18", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f32", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f25", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f24", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f11", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public Network2() {
        sg = createServerGraph();
    }

    public ServerGraph createServerGraph() {
        Server[] servers = new Server[20];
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
