package org.networkcalculus.dnc.measurements.networks;

import java.util.LinkedList;

import org.networkcalculus.dnc.AnalysisConfig.Multiplexing;
import org.networkcalculus.dnc.network.server_graph.Server;
import org.networkcalculus.dnc.network.server_graph.ServerGraph;
import org.networkcalculus.dnc.network.server_graph.ServerGraphFactory;

public class Network32 implements ServerGraphFactory {
    public ServerGraph sg;

    public void createServers1( ServerGraph sg, Server[] servers ) throws Exception {
        servers[0] = sg.addServer( "s0", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.77}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[22] = sg.addServer( "s22", NetworkParser.parseOldCurve( "SC{(0.0,0.0),24.91}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[18] = sg.addServer( "s18", NetworkParser.parseOldCurve( "SC{(0.0,0.0),14.39}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[27] = sg.addServer( "s27", NetworkParser.parseOldCurve( "SC{(0.0,0.0),8.16}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[26] = sg.addServer( "s26", NetworkParser.parseOldCurve( "SC{(0.0,0.0),53.84}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[32] = sg.addServer( "s32", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.79}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[35] = sg.addServer( "s35", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.44}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[4] = sg.addServer( "s4", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.16}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[11] = sg.addServer( "s11", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.37}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[39] = sg.addServer( "s39", NetworkParser.parseOldCurve( "SC{(0.0,0.0),31.84}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[24] = sg.addServer( "s24", NetworkParser.parseOldCurve( "SC{(0.0,0.0),8.01}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[41] = sg.addServer( "s41", NetworkParser.parseOldCurve( "SC{(0.0,0.0),9.87}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[46] = sg.addServer( "s46", NetworkParser.parseOldCurve( "SC{(0.0,0.0),20.82}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[16] = sg.addServer( "s16", NetworkParser.parseOldCurve( "SC{(0.0,0.0),16.12}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[8] = sg.addServer( "s8", NetworkParser.parseOldCurve( "SC{(0.0,0.0),23.87}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[49] = sg.addServer( "s49", NetworkParser.parseOldCurve( "SC{(0.0,0.0),71.98}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[7] = sg.addServer( "s7", NetworkParser.parseOldCurve( "SC{(0.0,0.0),11.88}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[33] = sg.addServer( "s33", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.41}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[30] = sg.addServer( "s30", NetworkParser.parseOldCurve( "SC{(0.0,0.0),6.45}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[12] = sg.addServer( "s12", NetworkParser.parseOldCurve( "SC{(0.0,0.0),15.80}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[44] = sg.addServer( "s44", NetworkParser.parseOldCurve( "SC{(0.0,0.0),60.05}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[14] = sg.addServer( "s14", NetworkParser.parseOldCurve( "SC{(0.0,0.0),56.61}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[42] = sg.addServer( "s42", NetworkParser.parseOldCurve( "SC{(0.0,0.0),101.22}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[1] = sg.addServer( "s1", NetworkParser.parseOldCurve( "SC{(0.0,0.0),16.33}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[52] = sg.addServer( "s52", NetworkParser.parseOldCurve( "SC{(0.0,0.0),83.45}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[31] = sg.addServer( "s31", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.05}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[5] = sg.addServer( "s5", NetworkParser.parseOldCurve( "SC{(0.0,0.0),10.10}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[10] = sg.addServer( "s10", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.57}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[55] = sg.addServer( "s55", NetworkParser.parseOldCurve( "SC{(0.0,0.0),32.47}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[19] = sg.addServer( "s19", NetworkParser.parseOldCurve( "SC{(0.0,0.0),17.83}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[23] = sg.addServer( "s23", NetworkParser.parseOldCurve( "SC{(0.0,0.0),18.20}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[36] = sg.addServer( "s36", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.14}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[38] = sg.addServer( "s38", NetworkParser.parseOldCurve( "SC{(0.0,0.0),43.86}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[40] = sg.addServer( "s40", NetworkParser.parseOldCurve( "SC{(0.0,0.0),127.03}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[34] = sg.addServer( "s34", NetworkParser.parseOldCurve( "SC{(0.0,0.0),33.17}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[20] = sg.addServer( "s20", NetworkParser.parseOldCurve( "SC{(0.0,0.0),16.66}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[47] = sg.addServer( "s47", NetworkParser.parseOldCurve( "SC{(0.0,0.0),87.93}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[13] = sg.addServer( "s13", NetworkParser.parseOldCurve( "SC{(0.0,0.0),15.46}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[15] = sg.addServer( "s15", NetworkParser.parseOldCurve( "SC{(0.0,0.0),28.79}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[51] = sg.addServer( "s51", NetworkParser.parseOldCurve( "SC{(0.0,0.0),28.32}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[29] = sg.addServer( "s29", NetworkParser.parseOldCurve( "SC{(0.0,0.0),15.41}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[45] = sg.addServer( "s45", NetworkParser.parseOldCurve( "SC{(0.0,0.0),29.45}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[53] = sg.addServer( "s53", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.02}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[6] = sg.addServer( "s6", NetworkParser.parseOldCurve( "SC{(0.0,0.0),5.12}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[25] = sg.addServer( "s25", NetworkParser.parseOldCurve( "SC{(0.0,0.0),11.84}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[37] = sg.addServer( "s37", NetworkParser.parseOldCurve( "SC{(0.0,0.0),41.65}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[43] = sg.addServer( "s43", NetworkParser.parseOldCurve( "SC{(0.0,0.0),36.03}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[28] = sg.addServer( "s28", NetworkParser.parseOldCurve( "SC{(0.0,0.0),21.89}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[3] = sg.addServer( "s3", NetworkParser.parseOldCurve( "SC{(0.0,0.0),12.15}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[21] = sg.addServer( "s21", NetworkParser.parseOldCurve( "SC{(0.0,0.0),22.15}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[54] = sg.addServer( "s54", NetworkParser.parseOldCurve( "SC{(0.0,0.0),7.80}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[50] = sg.addServer( "s50", NetworkParser.parseOldCurve( "SC{(0.0,0.0),15.64}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[17] = sg.addServer( "s17", NetworkParser.parseOldCurve( "SC{(0.0,0.0),25.03}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[2] = sg.addServer( "s2", NetworkParser.parseOldCurve( "SC{(0.0,0.0),53.42}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[9] = sg.addServer( "s9", NetworkParser.parseOldCurve( "SC{(0.0,0.0),20.91}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
        servers[48] = sg.addServer( "s48", NetworkParser.parseOldCurve( "SC{(0.0,0.0),29.85}" ), NetworkParser.parseOldCurve( "MSC{(0.0,0.0),0.0;!(0.0,Infinity),0.0}" ), Multiplexing.FIFO, true, true );
    }

    public void createTurns1( ServerGraph sg, Server[] servers ) throws Exception {
        sg.addTurn( "t11", servers[26], servers[40] );
        sg.addTurn( "t2", servers[14], servers[40] );
        sg.addTurn( "t42", servers[25], servers[30] );
        sg.addTurn( "t32", servers[40], servers[42] );
        sg.addTurn( "t68", servers[49], servers[53] );
        sg.addTurn( "t20", servers[51], servers[21] );
        sg.addTurn( "t46", servers[36], servers[9] );
        sg.addTurn( "t30", servers[44], servers[38] );
        sg.addTurn( "t3", servers[38], servers[15] );
        sg.addTurn( "t44", servers[29], servers[27] );
        sg.addTurn( "t62", servers[11], servers[51] );
        sg.addTurn( "t29", servers[44], servers[37] );
        sg.addTurn( "t47", servers[24], servers[20] );
        sg.addTurn( "t57", servers[6], servers[25] );
        sg.addTurn( "t17", servers[47], servers[43] );
        sg.addTurn( "t67", servers[49], servers[51] );
        sg.addTurn( "t41", servers[31], servers[19] );
        sg.addTurn( "t63", servers[11], servers[52] );
        sg.addTurn( "t84", servers[55], servers[2] );
        sg.addTurn( "t25", servers[34], servers[38] );
        sg.addTurn( "t8", servers[28], servers[7] );
        sg.addTurn( "t55", servers[43], servers[18] );
        sg.addTurn( "t14", servers[37], servers[28] );
        sg.addTurn( "t58", servers[6], servers[26] );
        sg.addTurn( "t33", servers[40], servers[43] );
        sg.addTurn( "t75", servers[5], servers[17] );
        sg.addTurn( "t28", servers[23], servers[45] );
        sg.addTurn( "t7", servers[8], servers[27] );
        sg.addTurn( "t83", servers[55], servers[1] );
        sg.addTurn( "t85", servers[3], servers[54] );
        sg.addTurn( "t61", servers[11], servers[50] );
        sg.addTurn( "t64", servers[52], servers[47] );
        sg.addTurn( "t80", servers[12], servers[3] );
        sg.addTurn( "t72", servers[48], servers[46] );
        sg.addTurn( "t27", servers[39], servers[33] );
        sg.addTurn( "t50", servers[15], servers[3] );
        sg.addTurn( "t37", servers[9], servers[53] );
        sg.addTurn( "t6", servers[8], servers[26] );
        sg.addTurn( "t48", servers[24], servers[22] );
        sg.addTurn( "t24", servers[34], servers[37] );
        sg.addTurn( "t69", servers[4], servers[55] );
        sg.addTurn( "t70", servers[45], servers[47] );
        sg.addTurn( "t82", servers[32], servers[8] );
        sg.addTurn( "t5", servers[8], servers[25] );
        sg.addTurn( "t31", servers[44], servers[39] );
        sg.addTurn( "t10", servers[26], servers[39] );
        sg.addTurn( "t13", servers[37], servers[27] );
        sg.addTurn( "t18", servers[47], servers[44] );
        sg.addTurn( "t59", servers[6], servers[28] );
        sg.addTurn( "t35", servers[9], servers[51] );
        sg.addTurn( "t76", servers[5], servers[18] );
        sg.addTurn( "t9", servers[26], servers[38] );
        sg.addTurn( "t49", servers[15], servers[1] );
        sg.addTurn( "t19", servers[51], servers[20] );
        sg.addTurn( "t77", servers[0], servers[21] );
        sg.addTurn( "t43", servers[29], servers[26] );
        sg.addTurn( "t52", servers[2], servers[16] );
        sg.addTurn( "t56", servers[43], servers[19] );
        sg.addTurn( "t86", servers[35], servers[14] );
        sg.addTurn( "t26", servers[34], servers[40] );
        sg.addTurn( "t54", servers[17], servers[44] );
        sg.addTurn( "t22", servers[22], servers[52] );
        sg.addTurn( "t15", servers[42], servers[48] );
        sg.addTurn( "t16", servers[42], servers[49] );
        sg.addTurn( "t73", servers[41], servers[29] );
        sg.addTurn( "t23", servers[22], servers[53] );
        sg.addTurn( "t79", servers[12], servers[2] );
        sg.addTurn( "t34", servers[50], servers[10] );
        sg.addTurn( "t45", servers[29], servers[28] );
        sg.addTurn( "t36", servers[9], servers[52] );
        sg.addTurn( "t51", servers[2], servers[14] );
        sg.addTurn( "t0", servers[14], servers[37] );
        sg.addTurn( "t53", servers[17], servers[42] );
        sg.addTurn( "t39", servers[13], servers[34] );
        sg.addTurn( "t78", servers[0], servers[22] );
        sg.addTurn( "t1", servers[14], servers[39] );
        sg.addTurn( "t21", servers[22], servers[50] );
        sg.addTurn( "t71", servers[45], servers[49] );
        sg.addTurn( "t87", servers[35], servers[15] );
        sg.addTurn( "t4", servers[38], servers[16] );
        sg.addTurn( "t12", servers[37], servers[25] );
        sg.addTurn( "t65", servers[52], servers[48] );
        sg.addTurn( "t66", servers[49], servers[50] );
        sg.addTurn( "t40", servers[31], servers[17] );
    }

    public void createFlows1( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();

        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f73", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f129", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f205", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f89", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f92", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        sg.addFlow( "f143", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        sg.addFlow( "f230", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f64", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[41] );
        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        sg.addFlow( "f193", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f125", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f44", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f26", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f212", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f93", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[24] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f18", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[51] );
        sg.addFlow( "f133", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f136", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f119", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f150", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f221", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f21", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        sg.addFlow( "f81", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        sg.addFlow( "f116", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        sg.addFlow( "f175", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f1", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f69", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[24] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f27", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f130", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f112", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        sg.addFlow( "f99", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        sg.addFlow( "f192", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        sg.addFlow( "f210", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[54] );
        sg.addFlow( "f3", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f137", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f113", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[54] );
        sg.addFlow( "f183", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[53] );
        sg.addFlow( "f96", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f61", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f232", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f186", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f63", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f68", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f138", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f152", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f59", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f101", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        sg.addFlow( "f131", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f25", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f70", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f20", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f189", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f181", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f165", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        servers_on_path_s.add( servers[30] );
        sg.addFlow( "f42", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f23", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[31] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f6", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f164", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f172", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f110", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f52", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f67", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f168", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f201", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        servers_on_path_s.add( servers[30] );
        sg.addFlow( "f46", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f231", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[31] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f199", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        sg.addFlow( "f49", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f153", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public void createFlows2( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();
        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f62", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        sg.addFlow( "f159", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        servers_on_path_s.add( servers[30] );
        sg.addFlow( "f17", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[24] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f79", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f122", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f182", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f72", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        sg.addFlow( "f115", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        sg.addFlow( "f160", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f33", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f139", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f77", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f60", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f24", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f91", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f237", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[28] );
        sg.addFlow( "f9", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[52] );
        sg.addFlow( "f22", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f57", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[25] );
        sg.addFlow( "f132", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f94", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f204", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[31] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f124", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f208", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f98", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f194", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f203", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f217", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f102", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[51] );
        sg.addFlow( "f114", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f11", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f196", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        sg.addFlow( "f120", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[24] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        servers_on_path_s.add( servers[30] );
        sg.addFlow( "f13", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f104", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f171", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f54", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f200", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f213", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f187", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f36", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f149", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        sg.addFlow( "f126", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f162", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f97", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[53] );
        sg.addFlow( "f240", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f151", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f45", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f34", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f238", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f216", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        sg.addFlow( "f233", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f106", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f156", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        sg.addFlow( "f142", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        sg.addFlow( "f220", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f161", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f185", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f218", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f12", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f40", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f226", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f121", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f7", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[53] );
        sg.addFlow( "f184", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public void createFlows3( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f56", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        sg.addFlow( "f242", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f135", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f90", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f140", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f38", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f223", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f118", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[31] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f234", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f117", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f78", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f83", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        sg.addFlow( "f55", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        sg.addFlow( "f128", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f227", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f31", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f154", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f66", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f148", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        sg.addFlow( "f167", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        sg.addFlow( "f222", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f95", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[24] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f214", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        sg.addFlow( "f2", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f105", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f191", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f190", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f28", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[41] );
        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f100", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f76", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f87", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f179", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f80", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f239", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[53] );
        sg.addFlow( "f145", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f163", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[41] );
        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        sg.addFlow( "f103", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f228", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f48", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f74", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[54] );
        sg.addFlow( "f144", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        sg.addFlow( "f209", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f207", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f71", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f10", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f188", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[36] );
        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        servers_on_path_s.add( servers[30] );
        sg.addFlow( "f235", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f111", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f14", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[6] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f75", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        sg.addFlow( "f65", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f47", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f173", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        servers_on_path_s.add( servers[30] );
        sg.addFlow( "f241", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f146", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f180", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f176", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f229", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[39] );
        servers_on_path_s.add( servers[33] );
        sg.addFlow( "f88", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[48] );
        servers_on_path_s.add( servers[46] );
        sg.addFlow( "f134", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f147", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f215", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[41] );
        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f50", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f178", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[41] );
        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f29", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[31] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f155", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        sg.addFlow( "f4", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public void createFlows4( ServerGraph sg, Server[] servers ) throws Exception {
        LinkedList<Server> servers_on_path_s = new LinkedList<Server>();
        servers_on_path_s.add( servers[0] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f225", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        servers_on_path_s.add( servers[10] );
        sg.addFlow( "f243", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f53", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f177", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[24] );
        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f82", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        sg.addFlow( "f141", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f169", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[48] );
        sg.addFlow( "f37", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f43", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[25] );
        sg.addFlow( "f35", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[32] );
        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f109", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        sg.addFlow( "f202", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        sg.addFlow( "f224", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f195", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[29] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f30", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[3] );
        servers_on_path_s.add( servers[54] );
        sg.addFlow( "f219", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        sg.addFlow( "f86", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f32", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f5", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[11] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[18] );
        sg.addFlow( "f84", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f206", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f108", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[27] );
        sg.addFlow( "f157", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f174", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[20] );
        sg.addFlow( "f19", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[35] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        sg.addFlow( "f41", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        sg.addFlow( "f107", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f15", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        sg.addFlow( "f166", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[12] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[50] );
        sg.addFlow( "f8", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[45] );
        sg.addFlow( "f236", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[28] );
        sg.addFlow( "f158", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[37] );
        sg.addFlow( "f211", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[5] );
        servers_on_path_s.add( servers[17] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[15] );
        servers_on_path_s.add( servers[1] );
        sg.addFlow( "f58", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        servers_on_path_s.add( servers[19] );
        sg.addFlow( "f39", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[23] );
        servers_on_path_s.add( servers[45] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f0", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[4] );
        servers_on_path_s.add( servers[55] );
        servers_on_path_s.add( servers[2] );
        servers_on_path_s.add( servers[14] );
        servers_on_path_s.add( servers[37] );
        servers_on_path_s.add( servers[28] );
        servers_on_path_s.add( servers[7] );
        sg.addFlow( "f170", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[13] );
        servers_on_path_s.add( servers[34] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[43] );
        sg.addFlow( "f123", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[9] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[39] );
        sg.addFlow( "f127", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[51] );
        sg.addFlow( "f51", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f198", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[22] );
        servers_on_path_s.add( servers[52] );
        servers_on_path_s.add( servers[47] );
        servers_on_path_s.add( servers[44] );
        servers_on_path_s.add( servers[38] );
        servers_on_path_s.add( servers[16] );
        sg.addFlow( "f85", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[44] );
        sg.addFlow( "f16", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

        servers_on_path_s.add( servers[8] );
        servers_on_path_s.add( servers[26] );
        servers_on_path_s.add( servers[40] );
        servers_on_path_s.add( servers[42] );
        servers_on_path_s.add( servers[49] );
        servers_on_path_s.add( servers[51] );
        servers_on_path_s.add( servers[21] );
        sg.addFlow( "f197", NetworkParser.parseOldCurve( "AC{(0.0,0.0),0.0;!(0.0,1.0),1.0}" ), servers_on_path_s );
        servers_on_path_s.clear();

    }

    public Network32() {
        sg = createServerGraph();
    }

    public ServerGraph createServerGraph() {
        Server[] servers = new Server[56];
        sg = new ServerGraph();
        try{
            createServers1( sg, servers );
            createTurns1( sg, servers );
            createFlows1( sg, servers );
            createFlows2( sg, servers );
            createFlows3( sg, servers );
            createFlows4( sg, servers );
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
