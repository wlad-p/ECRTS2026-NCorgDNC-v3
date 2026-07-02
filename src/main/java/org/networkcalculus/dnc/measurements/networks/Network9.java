package org.networkcalculus.dnc.measurements.networks;

import java.util.LinkedList;

import org.networkcalculus.dnc.AnalysisConfig.Multiplexing;
import org.networkcalculus.dnc.network.server_graph.Server;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;
import org.networkcalculus.dnc.network.server_graph.ServerGraphFactory;

public class Network9 implements ServerGraphFactory {
    public ServerGraph sg;

    public void createServers1( ServerGraph sg, Server[] servers ) throws Exception {
        servers[0] = sg.addServer( "s0", NetworkParser.parseOldCurve( "SC{(0.0,0.0),19.98}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[16] = sg.addServer( "s16", NetworkParser.parseOldCurve( "SC{(0.0,0.0),4.87}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[15] = sg.addServer( "s15", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.96}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[8] = sg.addServer( "s8", NetworkParser.parseOldCurve( "SC{(0.0,0.0),9.20}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[19] = sg.addServer( "s19", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.02}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[18] = sg.addServer( "s18", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.45}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[1] = sg.addServer( "s1", NetworkParser.parseOldCurve( "SC{(0.0,0.0),16.85}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[13] = sg.addServer( "s13", NetworkParser.parseOldCurve( "SC{(0.0,0.0),2.64}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[20] = sg.addServer( "s20", NetworkParser.parseOldCurve( "SC{(0.0,0.0),9.52}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[6] = sg.addServer( "s6", NetworkParser.parseOldCurve( "SC{(0.0,0.0),4.42}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[21] = sg.addServer( "s21", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.04}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[11] = sg.addServer( "s11", NetworkParser.parseOldCurve( "SC{(0.0,0.0),6.47}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[23] = sg.addServer( "s23", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.24}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[3] = sg.addServer( "s3", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.09}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[5] = sg.addServer( "s5", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.58}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[7] = sg.addServer( "s7", NetworkParser.parseOldCurve( "SC{(0.0,0.0),13.59}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[9] = sg.addServer( "s9", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.15}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[10] = sg.addServer( "s10", NetworkParser.parseOldCurve( "SC{(0.0,0.0),14.76}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[12] = sg.addServer( "s12", NetworkParser.parseOldCurve( "SC{(0.0,0.0),18.54}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[14] = sg.addServer( "s14", NetworkParser.parseOldCurve( "SC{(0.0,0.0),3.41}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[22] = sg.addServer( "s22", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.42}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[4] = sg.addServer( "s4", NetworkParser.parseOldCurve( "SC{(0.0,0.0),9.04}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[17] = sg.addServer( "s17", NetworkParser.parseOldCurve( "SC{(0.0,0.0),22.49}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[2] = sg.addServer( "s2", NetworkParser.parseOldCurve( "SC{(0.0,0.0),11.69}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
    }

    public void createTurns1( ServerGraph sg, Server[] servers ) throws Exception {
        sg.addTurn( "t4", servers[0], servers[19] );
        sg.addTurn( "t8", servers[2], servers[20] );
        sg.addTurn( "t10", servers[18], servers[22] );
        sg.addTurn( "t3", servers[10], servers[9] );
        sg.addTurn( "t25", servers[15], servers[9] );
        sg.addTurn( "t7", servers[6], servers[15] );
        sg.addTurn( "t11", servers[18], servers[23] );
        sg.addTurn( "t22", servers[1], servers[18] );
        sg.addTurn( "t24", servers[15], servers[7] );
        sg.addTurn( "t27", servers[16], servers[8] );
        sg.addTurn( "t19", servers[13], servers[21] );
        sg.addTurn( "t23", servers[8], servers[14] );
        sg.addTurn( "t16", servers[12], servers[23] );
        sg.addTurn( "t12", servers[21], servers[17] );
        sg.addTurn( "t9", servers[19], servers[3] );
        sg.addTurn( "t14", servers[4], servers[12] );
        sg.addTurn( "t15", servers[12], servers[21] );
        sg.addTurn( "t18", servers[22], servers[11] );
        sg.addTurn( "t1", servers[7], servers[12] );
        sg.addTurn( "t20", servers[13], servers[22] );
        sg.addTurn( "t2", servers[10], servers[8] );
        sg.addTurn( "t21", servers[17], servers[0] );
        sg.addTurn( "t26", servers[16], servers[7] );
        sg.addTurn( "t0", servers[7], servers[11] );
        sg.addTurn( "t5", servers[20], servers[1] );
        sg.addTurn( "t17", servers[22], servers[10] );
        sg.addTurn( "t6", servers[5], servers[2] );
        sg.addTurn( "t13", servers[4], servers[10] );
    }

    public void createFlows1( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f42", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        sg.addFlow( "f27", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[12] );
        sg.addFlow( "f7", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f0", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[23] );
        sg.addFlow( "f21", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[20] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f30", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f12", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f15", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[20] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f43", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f40", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f17", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f41", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[20] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f36", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[12] );
        sg.addFlow( "f37", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[2] );
        sg.addFlow( "f44", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f5", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        sg.addFlow( "f19", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f28", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f22", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[16] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[12] );
        sg.addFlow( "f26", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[8] );
        sg.addFlow( "f4", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f1", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f8", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f32", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        sg.addFlow( "f39", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f9", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f38", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        sg.addFlow( "f2", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        sg.addFlow( "f20", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f45", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[11] );
        sg.addFlow( "f46", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[20] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f23", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        sg.addFlow( "f11", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f16", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[20] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f3", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f34", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f24", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[16] );
        servers_on_path_s.add( servers[7] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f25", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        sg.addFlow( "f6", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f33", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        sg.addFlow( "f14", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[23] );
        sg.addFlow( "f31", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[21] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[19] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f13", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[0] );
        sg.addFlow( "f10", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f29", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[20] );
        servers_on_path_s.add( servers[1] );
        servers_on_path_s.add( servers[18] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[10] );
        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f18", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[16] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f35", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public Network9() {
        sg = createServerGraph();
    }

    public ServerGraph createServerGraph() {
        Server[] servers = new Server[24];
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