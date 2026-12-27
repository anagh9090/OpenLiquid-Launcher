package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class D4 implements C4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F4 f7593b;

    public /* synthetic */ D4(F4 f42, int i6) {
        this.f7592a = i6;
        this.f7593b = f42;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r0v157 ?? I:??[int, boolean]), method size: 4702
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final void b(byte[] r171, byte[] r172) {
        /*
            Method dump skipped, instructions count: 4702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.D4.b(byte[], byte[]):void");
    }

    private final void c(byte[] bArr, byte[] bArr2) {
        F4 f42 = this.f7593b;
        int i6 = f42.f7999K1;
        int i7 = f42.f8011P0;
        int i8 = (~i7) & i6;
        f42.f8073j0 = i8;
        int i9 = (~i8) & i6;
        f42.f8071i2 = i9;
        int i10 = f42.f8106s1;
        int i11 = f42.f8057e1;
        int i12 = ~i11;
        int i13 = f42.f8025U1 ^ i8;
        f42.f8025U1 = i13;
        int i14 = ((i10 | i9) & i12) ^ i13;
        f42.f8082m = i14;
        int i15 = i14 ^ f42.f8095p2;
        f42.f8095p2 = i15;
        int i16 = f42.f7964A2 ^ i13;
        int i17 = f42.f7971C1;
        int i18 = (i16 & i17) ^ f42.f8017R0;
        f42.f7964A2 = i18;
        int i19 = ((i8 ^ i10) & i11) ^ f42.f7970C0;
        f42.f8017R0 = i19;
        int i20 = f42.f8083m0;
        int i21 = (i18 ^ ((i19 ^ (i17 & i19)) | i20)) ^ f42.f8123x;
        f42.f8123x = i21;
        int i22 = i10 | i8;
        int i23 = ((~((i6 ^ i22) ^ f42.f8109t0)) & i17) ^ f42.f8006N0;
        int i24 = ~i20;
        int i25 = ~i10;
        int i26 = (~(i7 ^ (i8 & i25))) & i11;
        int i27 = (~(f42.f7980F ^ i22)) & i11;
        int i28 = (f42.f7969C & (~i6)) ^ f42.f8101r0;
        f42.f7969C = i28;
        int i29 = (i28 ^ f42.f7994J) ^ f42.f7986G1;
        int i30 = f42.f8114u1;
        int i31 = i30 | i29;
        int i32 = f42.f8028V1;
        int i33 = i32 ^ i31;
        f42.f7994J = i33;
        int i34 = i33 ^ f42.f8080l0;
        f42.f8080l0 = i34;
        int i35 = f42.f8046b0 ^ (i32 ^ (i30 & i29));
        f42.f8046b0 = i35;
        int i36 = i7 ^ i6;
        f42.f7999K1 = i36;
        int i37 = (~((i8 ^ (i25 & i36)) ^ i26)) & i17;
        int i38 = (i10 | i36) ^ i36;
        f42.f7986G1 = i38;
        int i39 = (((((f42.f8051c2 ^ i36) & i11) & i17) ^ i9) | i20) ^ i15;
        f42.f8051c2 = i39;
        int i40 = i39 ^ f42.f8059f;
        f42.f8059f = i40;
        int i41 = i10 ^ i36;
        f42.f8106s1 = i41;
        int i42 = f42.f8092p ^ i41;
        f42.f8092p = i42;
        int i43 = i42 ^ i37;
        f42.f8006N0 = i43;
        int i44 = i43 ^ f42.C2;
        f42.C2 = i44;
        int i45 = ~(i44 ^ f42.f8087n1);
        f42.f8087n1 = i45;
        int i46 = i41 ^ ((i36 ^ f42.f8086n0) & i11);
        f42.f8086n0 = i46;
        int i47 = i46 ^ ((i38 ^ i27) & i17);
        f42.f7970C0 = i47;
        int i48 = (i23 & i24) ^ i47;
        f42.f8109t0 = i48;
        int i49 = i48 ^ f42.f8081l1;
        f42.f8081l1 = i49;
        int i50 = f42.f8001L0;
        bArr2[0] = (byte) (i50 & 255);
        bArr2[1] = (byte) ((i50 >>> 8) & 255);
        bArr2[2] = (byte) ((i50 >>> 16) & 255);
        bArr2[3] = (byte) (i50 >> 24);
        int i51 = f42.f8058e2;
        bArr2[4] = (byte) (i51 & 255);
        bArr2[5] = (byte) ((i51 >>> 8) & 255);
        bArr2[6] = (byte) ((i51 >>> 16) & 255);
        bArr2[7] = (byte) (i51 >> 24);
        bArr2[8] = (byte) (i45 & 255);
        bArr2[9] = (byte) ((i45 >>> 8) & 255);
        bArr2[10] = (byte) ((i45 >>> 16) & 255);
        bArr2[11] = (byte) (i45 >> 24);
        int i52 = f42.f8054d1;
        bArr2[12] = (byte) (i52 & 255);
        bArr2[13] = (byte) ((i52 >>> 8) & 255);
        bArr2[14] = (byte) ((i52 >>> 16) & 255);
        bArr2[15] = (byte) (i52 >> 24);
        bArr2[16] = (byte) (i40 & 255);
        bArr2[17] = (byte) ((i40 >>> 8) & 255);
        bArr2[18] = (byte) ((i40 >>> 16) & 255);
        bArr2[19] = (byte) (i40 >> 24);
        int i53 = f42.e;
        bArr2[20] = (byte) (i53 & 255);
        bArr2[21] = (byte) ((i53 >>> 8) & 255);
        bArr2[22] = (byte) ((i53 >>> 16) & 255);
        bArr2[23] = (byte) (i53 >> 24);
        int i54 = f42.f8065h;
        bArr2[24] = (byte) (i54 & 255);
        bArr2[25] = (byte) ((i54 >>> 8) & 255);
        bArr2[26] = (byte) ((i54 >>> 16) & 255);
        bArr2[27] = (byte) (i54 >> 24);
        bArr2[28] = (byte) (i17 & 255);
        bArr2[29] = (byte) ((i17 >>> 8) & 255);
        bArr2[30] = (byte) ((i17 >>> 16) & 255);
        bArr2[31] = (byte) (i17 >> 24);
        int i55 = f42.f8072j;
        bArr2[32] = (byte) (i55 & 255);
        bArr2[33] = (byte) ((i55 >>> 8) & 255);
        bArr2[34] = (byte) ((i55 >>> 16) & 255);
        bArr2[35] = (byte) (i55 >> 24);
        int i56 = f42.f8122w2;
        bArr2[36] = (byte) (i56 & 255);
        bArr2[37] = (byte) ((i56 >>> 8) & 255);
        bArr2[38] = (byte) ((i56 >>> 16) & 255);
        bArr2[39] = (byte) (i56 >> 24);
        int i57 = f42.f8132z1;
        bArr2[40] = (byte) (i57 & 255);
        bArr2[41] = (byte) ((i57 >>> 8) & 255);
        bArr2[42] = (byte) ((i57 >>> 16) & 255);
        bArr2[43] = (byte) (i57 >> 24);
        int i58 = f42.f8075k;
        bArr2[44] = (byte) (i58 & 255);
        bArr2[45] = (byte) ((i58 >>> 8) & 255);
        bArr2[46] = (byte) ((i58 >>> 16) & 255);
        bArr2[47] = (byte) (i58 >> 24);
        int i59 = f42.f7985G0;
        bArr2[48] = (byte) (i59 & 255);
        bArr2[49] = (byte) ((i59 >>> 8) & 255);
        bArr2[50] = (byte) ((i59 >>> 16) & 255);
        bArr2[51] = (byte) (i59 >> 24);
        int i60 = f42.f7974D1;
        bArr2[52] = (byte) (i60 & 255);
        bArr2[53] = (byte) ((i60 >>> 8) & 255);
        bArr2[54] = (byte) ((i60 >>> 16) & 255);
        bArr2[55] = (byte) (i60 >> 24);
        int i61 = f42.f8033X0;
        bArr2[56] = (byte) (i61 & 255);
        bArr2[57] = (byte) ((i61 >>> 8) & 255);
        bArr2[58] = (byte) ((i61 >>> 16) & 255);
        bArr2[59] = (byte) (i61 >> 24);
        int i62 = f42.f8088o;
        bArr2[60] = (byte) (i62 & 255);
        bArr2[61] = (byte) ((i62 >>> 8) & 255);
        bArr2[62] = (byte) ((i62 >>> 16) & 255);
        bArr2[63] = (byte) (i62 >> 24);
        bArr2[64] = (byte) (i49 & 255);
        bArr2[65] = (byte) ((i49 >>> 8) & 255);
        bArr2[66] = (byte) ((i49 >>> 16) & 255);
        bArr2[67] = (byte) (i49 >> 24);
        int i63 = f42.f8050c1;
        bArr2[68] = (byte) (i63 & 255);
        bArr2[69] = (byte) ((i63 >>> 8) & 255);
        bArr2[70] = (byte) ((i63 >>> 16) & 255);
        bArr2[71] = (byte) (i63 >> 24);
        int i64 = f42.f8093p0;
        bArr2[72] = (byte) (i64 & 255);
        bArr2[73] = (byte) ((i64 >>> 8) & 255);
        bArr2[74] = (byte) ((i64 >>> 16) & 255);
        bArr2[75] = (byte) (i64 >> 24);
        int i65 = f42.f8047b1;
        bArr2[76] = (byte) (i65 & 255);
        bArr2[77] = (byte) ((i65 >>> 8) & 255);
        bArr2[78] = (byte) ((i65 >>> 16) & 255);
        bArr2[79] = (byte) (i65 >> 24);
        int i66 = f42.f8116v;
        bArr2[80] = (byte) (i66 & 255);
        bArr2[81] = (byte) ((i66 >>> 8) & 255);
        bArr2[82] = (byte) ((i66 >>> 16) & 255);
        bArr2[83] = (byte) (i66 >> 24);
        int i67 = f42.f8112u;
        bArr2[84] = (byte) (i67 & 255);
        bArr2[85] = (byte) ((i67 >>> 8) & 255);
        bArr2[86] = (byte) ((i67 >>> 16) & 255);
        bArr2[87] = (byte) (i67 >> 24);
        bArr2[88] = (byte) (i21 & 255);
        bArr2[89] = (byte) ((i21 >>> 8) & 255);
        bArr2[90] = (byte) ((i21 >>> 16) & 255);
        bArr2[91] = (byte) (i21 >> 24);
        int i68 = f42.f8120w;
        bArr2[92] = (byte) (i68 & 255);
        bArr2[93] = (byte) ((i68 >>> 8) & 255);
        bArr2[94] = (byte) ((i68 >>> 16) & 255);
        bArr2[95] = (byte) (i68 >> 24);
        int i69 = f42.f7978E1;
        bArr2[96] = (byte) (i69 & 255);
        bArr2[97] = (byte) ((i69 >>> 8) & 255);
        bArr2[98] = (byte) ((i69 >>> 16) & 255);
        bArr2[99] = (byte) (i69 >> 24);
        int i70 = f42.f8007N1;
        bArr2[100] = (byte) (i70 & 255);
        bArr2[101] = (byte) ((i70 >>> 8) & 255);
        bArr2[102] = (byte) ((i70 >>> 16) & 255);
        bArr2[103] = (byte) (i70 >> 24);
        int i71 = f42.f7981F0;
        bArr2[104] = (byte) (i71 & 255);
        bArr2[105] = (byte) ((i71 >>> 8) & 255);
        bArr2[106] = (byte) ((i71 >>> 16) & 255);
        bArr2[107] = (byte) (i71 >> 24);
        int i72 = f42.f7961A;
        bArr2[108] = (byte) (i72 & 255);
        bArr2[109] = (byte) ((i72 >>> 8) & 255);
        bArr2[110] = (byte) ((i72 >>> 16) & 255);
        bArr2[111] = (byte) (i72 >> 24);
        int i73 = f42.f7972D;
        bArr2[112] = (byte) (i73 & 255);
        bArr2[113] = (byte) ((i73 >>> 8) & 255);
        bArr2[114] = (byte) ((i73 >>> 16) & 255);
        bArr2[115] = (byte) (i73 >> 24);
        int i74 = f42.f8024U;
        bArr2[116] = (byte) (i74 & 255);
        bArr2[117] = (byte) ((i74 >>> 8) & 255);
        bArr2[118] = (byte) ((i74 >>> 16) & 255);
        bArr2[119] = (byte) (i74 >> 24);
        int i75 = f42.f7990H1;
        bArr2[120] = (byte) (i75 & 255);
        bArr2[121] = (byte) ((i75 >>> 8) & 255);
        bArr2[122] = (byte) ((i75 >>> 16) & 255);
        bArr2[123] = (byte) (i75 >> 24);
        int i76 = f42.h1;
        bArr2[124] = (byte) (i76 & 255);
        bArr2[125] = (byte) ((i76 >>> 8) & 255);
        bArr2[126] = (byte) ((i76 >>> 16) & 255);
        bArr2[127] = (byte) (i76 >> 24);
        int i77 = f42.f8070i1;
        bArr2[128] = (byte) (i77 & 255);
        bArr2[129] = (byte) ((i77 >>> 8) & 255);
        bArr2[130] = (byte) ((i77 >>> 16) & 255);
        bArr2[131] = (byte) (i77 >> 24);
        int i78 = f42.f7984G;
        bArr2[132] = (byte) (i78 & 255);
        bArr2[133] = (byte) ((i78 >>> 8) & 255);
        bArr2[134] = (byte) ((i78 >>> 16) & 255);
        bArr2[135] = (byte) (i78 >> 24);
        int i79 = f42.f8022T0;
        bArr2[136] = (byte) (i79 & 255);
        bArr2[137] = (byte) ((i79 >>> 8) & 255);
        bArr2[138] = (byte) ((i79 >>> 16) & 255);
        bArr2[139] = (byte) (i79 >> 24);
        int i80 = f42.f8084m2;
        bArr2[140] = (byte) (i80 & 255);
        bArr2[141] = (byte) ((i80 >>> 8) & 255);
        bArr2[142] = (byte) ((i80 >>> 16) & 255);
        bArr2[143] = (byte) (i80 >> 24);
        int i81 = f42.f8000L;
        bArr2[144] = (byte) (i81 & 255);
        bArr2[145] = (byte) ((i81 >>> 8) & 255);
        bArr2[146] = (byte) ((i81 >>> 16) & 255);
        bArr2[147] = (byte) (i81 >> 24);
        int i82 = f42.l2;
        bArr2[148] = (byte) (i82 & 255);
        bArr2[149] = (byte) ((i82 >>> 8) & 255);
        bArr2[150] = (byte) ((i82 >>> 16) & 255);
        bArr2[151] = (byte) (i82 >> 24);
        int i83 = f42.R1;
        bArr2[152] = (byte) (i83 & 255);
        bArr2[153] = (byte) ((i83 >>> 8) & 255);
        bArr2[154] = (byte) ((i83 >>> 16) & 255);
        bArr2[155] = (byte) (i83 >> 24);
        int i84 = f42.f8032X;
        bArr2[156] = (byte) (i84 & 255);
        bArr2[157] = (byte) ((i84 >>> 8) & 255);
        bArr2[158] = (byte) ((i84 >>> 16) & 255);
        bArr2[159] = (byte) (i84 >> 24);
        int i85 = f42.f8010P;
        bArr2[160] = (byte) (i85 & 255);
        bArr2[161] = (byte) ((i85 >>> 8) & 255);
        bArr2[162] = (byte) ((i85 >>> 16) & 255);
        bArr2[163] = (byte) (i85 >> 24);
        int i86 = f42.f8068i;
        bArr2[164] = (byte) (i86 & 255);
        bArr2[165] = (byte) ((i86 >>> 8) & 255);
        bArr2[166] = (byte) ((i86 >>> 16) & 255);
        bArr2[167] = (byte) (i86 >> 24);
        int i87 = f42.f8056e0;
        bArr2[168] = (byte) (i87 & 255);
        bArr2[169] = (byte) ((i87 >>> 8) & 255);
        bArr2[170] = (byte) ((i87 >>> 16) & 255);
        bArr2[171] = (byte) (i87 >> 24);
        int i88 = f42.f8042a0;
        bArr2[172] = (byte) (i88 & 255);
        bArr2[173] = (byte) ((i88 >>> 8) & 255);
        bArr2[174] = (byte) ((i88 >>> 16) & 255);
        bArr2[175] = (byte) (i88 >> 24);
        int i89 = f42.f8021T;
        bArr2[176] = (byte) (i89 & 255);
        bArr2[177] = (byte) ((i89 >>> 8) & 255);
        bArr2[178] = (byte) ((i89 >>> 16) & 255);
        bArr2[179] = (byte) (i89 >> 24);
        bArr2[180] = (byte) (i7 & 255);
        bArr2[181] = (byte) ((i7 >>> 8) & 255);
        bArr2[182] = (byte) ((i7 >>> 16) & 255);
        bArr2[183] = (byte) (i7 >> 24);
        int i90 = f42.f8026V;
        bArr2[184] = (byte) (i90 & 255);
        bArr2[185] = (byte) ((i90 >>> 8) & 255);
        bArr2[186] = (byte) ((i90 >>> 16) & 255);
        bArr2[187] = (byte) (i90 >> 24);
        int i91 = f42.f8105s0;
        bArr2[188] = (byte) (i91 & 255);
        bArr2[189] = (byte) ((i91 >>> 8) & 255);
        bArr2[190] = (byte) ((i91 >>> 16) & 255);
        bArr2[191] = (byte) (i91 >> 24);
        int i92 = f42.f8079l;
        bArr2[192] = (byte) (i92 & 255);
        bArr2[193] = (byte) ((i92 >>> 8) & 255);
        bArr2[194] = (byte) ((i92 >>> 16) & 255);
        bArr2[195] = (byte) (i92 >> 24);
        int i93 = f42.f7995J0;
        bArr2[196] = (byte) (i93 & 255);
        bArr2[197] = (byte) ((i93 >>> 8) & 255);
        bArr2[198] = (byte) ((i93 >>> 16) & 255);
        bArr2[199] = (byte) (i93 >> 24);
        int i94 = f42.f8038Z;
        bArr2[200] = (byte) (i94 & 255);
        bArr2[201] = (byte) ((i94 >>> 8) & 255);
        bArr2[202] = (byte) ((i94 >>> 16) & 255);
        bArr2[203] = (byte) (i94 >> 24);
        int i95 = f42.f7973D0;
        bArr2[204] = (byte) (i95 & 255);
        bArr2[205] = (byte) ((i95 >>> 8) & 255);
        bArr2[206] = (byte) ((i95 >>> 16) & 255);
        bArr2[207] = (byte) (i95 >> 24);
        bArr2[208] = (byte) (i35 & 255);
        bArr2[209] = (byte) ((i35 >>> 8) & 255);
        bArr2[210] = (byte) ((i35 >>> 16) & 255);
        bArr2[211] = (byte) (i35 >> 24);
        bArr2[212] = (byte) (i11 & 255);
        bArr2[213] = (byte) ((i11 >>> 8) & 255);
        bArr2[214] = (byte) ((i11 >>> 16) & 255);
        bArr2[215] = (byte) (i11 >> 24);
        int i96 = f42.f8053d0;
        bArr2[216] = (byte) (i96 & 255);
        bArr2[217] = (byte) ((i96 >>> 8) & 255);
        bArr2[218] = (byte) ((i96 >>> 16) & 255);
        bArr2[219] = (byte) (i96 >> 24);
        int i97 = f42.f8018S;
        bArr2[220] = (byte) (i97 & 255);
        bArr2[221] = (byte) ((i97 >>> 8) & 255);
        bArr2[222] = (byte) ((i97 >>> 16) & 255);
        bArr2[223] = (byte) (i97 >> 24);
        int i98 = f42.f8061f2;
        bArr2[224] = (byte) (i98 & 255);
        bArr2[225] = (byte) ((i98 >>> 8) & 255);
        bArr2[226] = (byte) ((i98 >>> 16) & 255);
        bArr2[227] = (byte) (i98 >> 24);
        int i99 = f42.f7982F1;
        bArr2[228] = (byte) (i99 & 255);
        bArr2[229] = (byte) ((i99 >>> 8) & 255);
        bArr2[230] = (byte) ((i99 >>> 16) & 255);
        bArr2[231] = (byte) (i99 >> 24);
        int i100 = f42.f8102r1;
        bArr2[232] = (byte) (i100 & 255);
        bArr2[233] = (byte) ((i100 >>> 8) & 255);
        bArr2[234] = (byte) ((i100 >>> 16) & 255);
        bArr2[235] = (byte) (i100 >> 24);
        int i101 = f42.f8107s2;
        bArr2[236] = (byte) (i101 & 255);
        bArr2[237] = (byte) ((i101 >>> 8) & 255);
        bArr2[238] = (byte) ((i101 >>> 16) & 255);
        bArr2[239] = (byte) (i101 >> 24);
        int i102 = f42.b2;
        bArr2[240] = (byte) (i102 & 255);
        bArr2[241] = (byte) ((i102 >>> 8) & 255);
        bArr2[242] = (byte) ((i102 >>> 16) & 255);
        bArr2[243] = (byte) (i102 >> 24);
        int i103 = f42.f7977E0;
        bArr2[244] = (byte) (i103 & 255);
        bArr2[245] = (byte) ((i103 >>> 8) & 255);
        bArr2[246] = (byte) ((i103 >>> 16) & 255);
        bArr2[247] = (byte) (i103 >> 24);
        bArr2[248] = (byte) (i34 & 255);
        bArr2[249] = (byte) ((i34 >>> 8) & 255);
        bArr2[250] = (byte) ((i34 >>> 16) & 255);
        bArr2[251] = (byte) (i34 >> 24);
        int i104 = f42.f7998K0;
        bArr2[252] = (byte) (i104 & 255);
        bArr2[253] = (byte) ((i104 >>> 8) & 255);
        bArr2[254] = (byte) ((i104 >>> 16) & 255);
        bArr2[255] = (byte) (i104 >> 24);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r3v45 ?? I:??[int, boolean, short, byte, char]), method size: 2848
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final void d(byte[] r101, byte[] r102) {
        /*
            Method dump skipped, instructions count: 2848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.D4.d(byte[], byte[]):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r34v4 ?? I:??[int, boolean]), method size: 2838
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final void e(byte[] r139, byte[] r140) {
        /*
            Method dump skipped, instructions count: 2838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.D4.e(byte[], byte[]):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r0v128 ?? I:??[int, boolean]), method size: 2909
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final void f(byte[] r138, byte[] r139) {
        /*
            Method dump skipped, instructions count: 2909
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.D4.f(byte[], byte[]):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r0v32 ?? I:??[int, boolean, short, byte, char]), method size: 3020
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // com.google.android.gms.internal.ads.C4
    public final void a(byte[] r95, byte[] r96) {
        /*
            Method dump skipped, instructions count: 3020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.D4.a(byte[], byte[]):void");
    }
}
