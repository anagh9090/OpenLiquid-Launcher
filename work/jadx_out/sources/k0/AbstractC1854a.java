package k0;

import I4.d;
import android.os.Parcel;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.B;
import com.google.android.gms.internal.ads.AbstractC0821jb;
import com.google.android.gms.internal.ads.Up;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import u.f;

/* renamed from: k0.a */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1854a {
    public static final void a(int i6, View view) {
        int a6 = f.a(i6);
        if (a6 != 0) {
            if (a6 != 1) {
                if (a6 != 2) {
                    if (a6 == 3) {
                        if (B.A(2)) {
                            Objects.toString(view);
                        }
                        view.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (B.A(2)) {
                    Objects.toString(view);
                }
                view.setVisibility(8);
                return;
            }
            if (B.A(2)) {
                Objects.toString(view);
            }
            view.setVisibility(0);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            if (B.A(2)) {
                view.toString();
                viewGroup.toString();
            }
            viewGroup.removeView(view);
        }
    }

    public static int b(int i6) {
        if (i6 != 0) {
            if (i6 == 4) {
                return 4;
            }
            if (i6 == 8) {
                return 3;
            }
            throw new IllegalArgumentException(Up.j(i6, "Unknown visibility "));
        }
        return 2;
    }

    public static int c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return b(view.getVisibility());
    }

    public static final boolean d(int i6) {
        if (i6 != 3 && i6 != 4 && i6 != 6) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ int e(int i6) {
        switch (i6) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 7;
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
                return 10;
            case 9:
                return 11;
            case 10:
                return 12;
            case 11:
                return 13;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String f(int i6) {
        if (i6 == 1) {
            return "htmlDisplay";
        }
        if (i6 == 2) {
            return "nativeDisplay";
        }
        if (i6 == 3) {
            return "video";
        }
        throw null;
    }

    public static /* synthetic */ String g(int i6) {
        if (i6 == 1) {
            return "beginToRender";
        }
        if (i6 == 2) {
            return "definedByJavascript";
        }
        if (i6 == 3) {
            return "onePixel";
        }
        if (i6 == 4) {
            return "unspecified";
        }
        throw null;
    }

    public static /* synthetic */ int h(int i6) {
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2) {
            return 1;
        }
        if (i6 == 3) {
            return 1000;
        }
        throw null;
    }

    public static /* synthetic */ String i(int i6) {
        switch (i6) {
            case 1:
                return "api-call";
            case 2:
                return "dynamite-enter";
            case 3:
                return "client-signals-start";
            case 4:
                return "client-signals-end";
            case 5:
                return "service-connected";
            case 6:
                return "gms-signals-start";
            case 7:
                return "gms-signals-end";
            case 8:
                return "get-signals-sdkcore-start";
            case 9:
                return "get-signals-sdkcore-end";
            case 10:
                return "get-ad-dictionary-sdkcore-start";
            case 11:
                return "get-ad-dictionary-sdkcore-end";
            case 12:
                return "http-response-ready";
            case 13:
                return "server-response-parse-start";
            case 14:
                return "public-api-callback";
            default:
                throw null;
        }
    }

    public static float j(float f6, float f7, float f8, float f9) {
        return (f8 - (f6 * f7)) * f9;
    }

    public static InterfaceC1722a k(Parcel parcel) {
        InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
        parcel.recycle();
        return A22;
    }

    public static ClassCastException l(int i6, ArrayList arrayList) {
        arrayList.get(i6).getClass();
        return new ClassCastException();
    }

    public static ClassCastException m(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String n(int i6, String str, String str2) {
        return str + i6 + str2;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder p(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void q(int i6, String str) {
        if (i6 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(d.g(str));
        d.h(nullPointerException, d.class.getName());
        throw nullPointerException;
    }

    public static void r(int i6, HashMap hashMap, String str, int i7, String str2) {
        hashMap.put(str, Integer.valueOf(i6));
        hashMap.put(str2, Integer.valueOf(i7));
    }

    public static /* synthetic */ void s(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void t(String str, int i6) {
        AbstractC0821jb.x(str + i6);
    }

    public static void u(String str, String str2) {
        AbstractC0821jb.x(str2.concat(String.valueOf(str)));
    }

    public static /* synthetic */ boolean v(Object obj) {
        return obj != null;
    }

    public static /* synthetic */ String w(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? "null" : "VIDEO" : "NATIVE_DISPLAY" : "HTML_DISPLAY";
    }

    public static /* synthetic */ String x(int i6) {
        switch (i6) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }
}
