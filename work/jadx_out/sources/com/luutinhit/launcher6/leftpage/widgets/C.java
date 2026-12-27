package com.luutinhit.launcher6.leftpage.widgets;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final String f18553a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18554b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18555c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18556d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final String f18557f;
    public final String g;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (r15.equals("glass") == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C(String str, int i6, int i7, int i8, boolean z5, String str2, String str3) {
        char c6;
        char c7 = 4;
        this.f18553a = str;
        this.f18554b = i6;
        this.f18555c = i7;
        this.f18556d = i8;
        this.e = z5;
        ConcurrentHashMap concurrentHashMap = D.f18611a;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -178324674:
                    if (str2.equals("calendar")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3045944:
                    if (str2.equals("cake")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3540562:
                    if (str2.equals("star")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 99151942:
                    if (str2.equals("heart")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 106748508:
                    if (str2.equals("plane")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
            }
            this.f18557f = str2;
            if (str3 != null) {
                switch (str3.hashCode()) {
                    case 3027034:
                        if (str3.equals("blue")) {
                            c7 = 0;
                            break;
                        }
                        c7 = 65535;
                        break;
                    case 3075958:
                        if (str3.equals("dark")) {
                            c7 = 1;
                            break;
                        }
                        c7 = 65535;
                        break;
                    case 3441014:
                        if (str3.equals("pink")) {
                            c7 = 2;
                            break;
                        }
                        c7 = 65535;
                        break;
                    case 92926179:
                        if (str3.equals("amber")) {
                            c7 = 3;
                            break;
                        }
                        c7 = 65535;
                        break;
                    case 98436988:
                        break;
                    case 98619139:
                        if (str3.equals("green")) {
                            c7 = 5;
                            break;
                        }
                        c7 = 65535;
                        break;
                    default:
                        c7 = 65535;
                        break;
                }
                switch (c7) {
                }
                this.g = str3;
            }
            str3 = "blue";
            this.g = str3;
        }
        str2 = "star";
        this.f18557f = str2;
        if (str3 != null) {
        }
        str3 = "blue";
        this.g = str3;
    }
}
