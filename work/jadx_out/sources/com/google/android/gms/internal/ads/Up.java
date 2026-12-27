package com.google.android.gms.internal.ads;

import android.content.ContentProviderClient;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.ExecutorService;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract /* synthetic */ class Up {
    public static /* synthetic */ boolean a(int i6) {
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return false;
        }
        if (i6 == 4 || i6 == 5) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ float b(int i6) {
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return 0.0f;
        }
        if (i6 == 4) {
            return 1.0f;
        }
        throw null;
    }

    public static /* synthetic */ float c(int i6) {
        if (i6 == 1 || i6 == 2) {
            return 0.0f;
        }
        if (i6 == 3) {
            return 1.0f;
        }
        if (i6 == 4) {
            return 0.0f;
        }
        throw null;
    }

    public static int d(int i6, float f6, float f7) {
        return Math.max(i6, Math.round(f6 * f7));
    }

    public static int e(int i6, int i7, int i8) {
        return AA.Z(i6) + i7 + i8;
    }

    public static int f(int i6, int i7, int i8, int i9) {
        return AA.Z(i6) + i7 + i8 + i9;
    }

    public static View g(ViewGroup viewGroup, int i6, ViewGroup viewGroup2, boolean z5) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i6, viewGroup2, z5);
    }

    public static NullPointerException h(Throwable th, String str, Throwable th2) {
        com.bumptech.glide.d.h0(th);
        NullPointerException nullPointerException = new NullPointerException(str);
        nullPointerException.initCause(th2);
        return nullPointerException;
    }

    public static String i(int i6, int i7, String str, String str2) {
        return str + i6 + str2 + i7;
    }

    public static String j(int i6, String str) {
        return str + i6;
    }

    public static String k(Uri uri, String str) {
        return str + uri;
    }

    public static String l(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.G());
        return sb.toString();
    }

    public static String m(String str, long j6) {
        return str + j6;
    }

    public static String n(String str, String str2) {
        return str + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(StringBuilder sb, int i6, String str) {
        sb.append(i6);
        sb.append(str);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder r(String str, int i6, String str2, int i7, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i6);
        sb.append(str2);
        sb.append(i7);
        sb.append(str3);
        return sb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void s(ContentProviderClient contentProviderClient) {
        if (contentProviderClient instanceof AutoCloseable) {
            contentProviderClient.close();
        } else if (contentProviderClient instanceof ExecutorService) {
            B2.a.u((ExecutorService) contentProviderClient);
        } else {
            contentProviderClient.release();
        }
    }

    public static /* bridge */ /* synthetic */ boolean t(com.luutinhit.launcherios.activity.O o5) {
        return AbstractC1854a.v(o5);
    }

    public static /* synthetic */ String u(int i6) {
        switch (i6) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String v(int i6) {
        switch (i6) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
