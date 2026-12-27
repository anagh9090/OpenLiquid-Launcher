package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class K4 implements J4 {

    /* renamed from: I, reason: collision with root package name */
    public static volatile X4 f9000I = null;

    /* renamed from: J, reason: collision with root package name */
    public static final Object f9001J = new Object();

    /* renamed from: K, reason: collision with root package name */
    public static boolean f9002K = false;

    /* renamed from: L, reason: collision with root package name */
    public static long f9003L;

    /* renamed from: M, reason: collision with root package name */
    public static O4 f9004M;

    /* renamed from: N, reason: collision with root package name */
    public static C0547d5 f9005N;

    /* renamed from: O, reason: collision with root package name */
    public static C1373w f9006O;

    /* renamed from: C, reason: collision with root package name */
    public final DisplayMetrics f9009C;

    /* renamed from: D, reason: collision with root package name */
    public final C0922lo f9010D;

    /* renamed from: E, reason: collision with root package name */
    public final boolean f9011E;

    /* renamed from: F, reason: collision with root package name */
    public final String f9012F;

    /* renamed from: G, reason: collision with root package name */
    public ViewOnAttachStateChangeListenerC0460b5 f9013G;

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f9014H;

    /* renamed from: k, reason: collision with root package name */
    public MotionEvent f9015k;

    /* renamed from: t, reason: collision with root package name */
    public double f9024t;

    /* renamed from: u, reason: collision with root package name */
    public double f9025u;

    /* renamed from: v, reason: collision with root package name */
    public double f9026v;

    /* renamed from: w, reason: collision with root package name */
    public float f9027w;

    /* renamed from: x, reason: collision with root package name */
    public float f9028x;

    /* renamed from: y, reason: collision with root package name */
    public float f9029y;

    /* renamed from: z, reason: collision with root package name */
    public float f9030z;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f9016l = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public long f9017m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f9018n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f9019o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f9020p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f9021q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f9022r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f9023s = 0;

    /* renamed from: A, reason: collision with root package name */
    public boolean f9007A = false;

    /* renamed from: B, reason: collision with root package name */
    public boolean f9008B = false;

    public K4(Context context, String str, boolean z5) {
        try {
            B4.b();
            this.f9009C = context.getResources().getDisplayMetrics();
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
                this.f9010D = new C0922lo(6);
            }
        } catch (Throwable unused) {
        }
        this.f9011E = false;
        this.f9014H = new HashMap();
        this.f9012F = str;
        this.f9011E = z5;
    }

    public static X4 n(Context context, boolean z5) {
        if (f9000I == null) {
            synchronized (f9001J) {
                try {
                    if (f9000I == null) {
                        X4 b2 = X4.b(context, z5);
                        if (b2.f10912p) {
                            try {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14525U2)).booleanValue()) {
                                    b2.d("8E4cUkgIY9w8/0qt+Oeyh9wfu9tQKpeKsR+Ou+hsYewuB4uFdKW1FI4W+bAZwe0B", "JAIugkcNQRXP51pRzjbhWzeihtmzLSCJCmT0+GTbkts=", new Class[0]);
                                }
                            } catch (IllegalStateException unused) {
                            }
                            b2.d("FLgp79R6LGLnWDio6G1XBjsjORgKSjLkdakyn5bigQludVyQtVZMhDAlppvakfKf", "oPDFFWKd1EuWWR8iem/Fb2LK/5grpy+LhaDBlMcgIHs=", Context.class);
                            b2.d("LYoHKR17UvbUNibqKPKJklawQJNaw1zk7CnhZAC68YBTzC7x4MYQVXp9Sihs98Ok", "ngqbGKXcQCvq0ft27xRzOzNoEVN+ei+Vq2+CNx9QQMc=", Context.class);
                            b2.d("/W2ZEuHT/JiI5/Zhh6jV6ATrrvF8IBtmITl+4IJczntAr46Ow/LitCqqOR0RyWN9", "0yxvRSsGg+/BBPRqwe1F54W0T+vv1NRnE+jebtT36Vo=", Context.class);
                            b2.d("2/TrxXzdli4Us4FPDPyGZmc5MrxtH8QgmFF/OAjS44SLVVLbzYRftaNDX3sVzVmu", "9ObkV+9nuY0gPBNLH25GoxM7YATuF1pi7IORvVFb3+Q=", Context.class);
                            b2.d("I0TLK4/NNf4PWI9wQGA/sSwUTUIPgbxkHrNqtFLC41yDeZSimeJq/+llE4fAA31b", "eUrWQVF8FAlcOLX3Auj55rxdEWjF+0P5JAPLCHVKKQw=", Context.class);
                            Class cls = Boolean.TYPE;
                            b2.d("WfvM4SeNDVyFarUKUVpVTE2MRQkjnaN4GpgwC5lMrmyQkCennlTSSkgCAZvzOVXK", "Kq6mcF8LH4HqXGyg5/DR3VvLtDExNTPXoCRIPhkdOGM=", Context.class, cls);
                            b2.d("5HcA415u1KU8m2yVlDZBhQQK+0IFNRmmWPxuAq0DnfPzSdJ/uWlnYMD1kKfkH6cZ", "u7Ufq5yuXkEXg69T8jpWuOOX55Q9g2DSVI1gtbNUvY8=", Context.class);
                            b2.d("d7YRusR2mxxBt1bBYjK2gXVvJl/MfqFw2IiZZVeFOFqksQBErGXLOKgf56kYtWpK", "q4VBjxb/Ij/RcUKEcmQK+TpC64QFNLpq6sfIawaWN1g=", Context.class);
                            b2.d("16uR6W3k1bZ4BnJYWpDTlOvAXuv/RI3aMtmw+ik1GAP8KUG8+/FyCO/dw3r9C2K9", "t+CAjrsoEFEWDgC/oCfdqxFl31lIReQPqb6CaFb+1Y0=", MotionEvent.class, DisplayMetrics.class);
                            b2.d("gYgEHbtWs2qrOou4Pi9x8/evNQKl7xufkAwk8FBwpKpll2nmAbj5wvKo77J2SETY", "/hRWEzoUI9HOo/QM2sB1bqBByMO5aBMH0t/CqMPWarY=", MotionEvent.class, DisplayMetrics.class);
                            b2.d("Rx5KxmHu63h8QT7T4cYR2mu7F4LQnYkocG/Azb9HP8ZHyjUHnRxxCuB99BIp3kbl", "3fysZeGzwX+hqd2f4+qtlSho+oF+DeFl9kzKrTFOSWo=", new Class[0]);
                            b2.d("5kY1EQ+6snGNdZX1BEywItRy0EAwZ4DbRiPucqHAgfZR8kr75HzXIMEIf0cE9z11", "NtWyZSC7qBNyKPaXbOjRpNaZGUUAwpDpvYkB4v1ZH9M=", new Class[0]);
                            b2.d("+pOuZc4XP/KXmz3ZcR0Th/zrptiqFMKeADXdr6ffDtBODTAlpCvFIUU/DK0sXoAh", "l4qa5EABhdRHJHltXD4U8dy0wNZl4oyoZ9TbFONnMI4=", new Class[0]);
                            b2.d("KvkOAolI09ZSAixqGUOtipMDBdKXVlslzVnQOpfDZOEJW+xbFKrK173Gu3h1RVkI", "SkMlFTLt8H3eQLYvgf87g2pXBfp4xPpxL3RMs974XSU=", new Class[0]);
                            b2.d("tnRfJM39LV6MDlXml8e8fAfi5JhKcsRyFSmagsP97rbE/0XgA5fRVLlLbAYUcu57", "TvLSh+Eka5RyCXMK4IvAvP4vfksx/KqJwxjzSKu7qQs=", new Class[0]);
                            b2.d("6JHAw9/xzu8LcH4q9f7Udi9sTntehS9dfukXhX8DEHhp54WYBhd6ZhWkqnOAMGmY", "bFK3lRg0oaTUwYDrSsMiLa/j4LG9nRlI5KKEyt63x08=", new Class[0]);
                            b2.d("iz9pI8M74OdFMOjBXhk6CVKK/c29GtinDT3TfbuphLdYOSnoV+Rg8WuW9whaa7rD", "AMztxBQmasdCMrU1nlH2RhtlfSPsjcYFxTHFmKvCDYM=", Context.class, cls, String.class);
                            b2.d("9douHjmTTjq3N4YYUdzzHaKyxIqsB5K92p8t26vKQB1HahpVak+32YHan4LmgLPE", "q6oLc2ULDKRAR1VDdX5lO9/kb0NHjx7PMACMr/7cZL8=", StackTraceElement[].class);
                            b2.d("fHaUCxrr3fcbpdQPVJw6OSoHeHoizr6wmxmAsnLvDUhuNG2u8ebKX4VPxAoXSx4W", "K/sgHSTVeE1LLZ4HP+m5KF6ND+k7W4ID3M3VTul8bAI=", View.class, DisplayMetrics.class, cls, cls);
                            b2.d("vvYcBqgI4aoC3GZZ7n1bdLp71k52s6EJLh0/nA6ME39LmvOZf3TBZ+H4xg1YfQXg", "6jGSPrUM0+2YrTO2vsTOKq3+XL/IfUFs5oxZaSEvsQg=", Context.class, cls);
                            b2.d("GC4CZUnPsyUcm5NrWw7C8gSktjb/gtBCDrSKBLlqImuOnQy7zHyo6XlIzkH3EMVH", "Kx8fghNUQq+sA+EfmK6qh0KjuKvw753ECuaCFV8szVM=", View.class, Activity.class, cls);
                            b2.d("1LUIVO6lhWmBJfHw9DMAIriIU/Yodc7yYpCjENKu6ENqSuhgH3MJrJCpj/jKq6Pa", "V8P78mWO+MxnWR283vMX+BSDXEvrm8XlQCYXMpvUe5w=", Long.TYPE);
                            b2.d("g3h/WBQ8k1SqFyNwcX6aXlyabMyZPKS0QgL4qcVfix1XI+70++CdiHkDZKRlUPQw", "8DR7pqgII7Dvg/rx7G/5VQ7MbFexA62WxQA5oVjQDIU=", new Class[0]);
                            try {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14542X2)).booleanValue()) {
                                    b2.d("0njjbCFUq6vJ1UgnErUI7KEtLgZLN7V9IJ5yZ3QtzXmjMaTjzKInpeDNakYTgh0P", "C8NIMy/t/HZjKrbJt0Xe/Cv+czK1jvEhHHQsIVfXSJE=", Context.class);
                                }
                            } catch (IllegalStateException unused2) {
                            }
                            b2.d("SHfJbyMgI7MrHewwYoTmYsM7CTkziBSZ0pvzhPCRWcLGoNw6AaEZWLqlKa0dpKuD", "SxHy+zpC+eGmQUPW4BYYcldQdVxiSSVnY0gIrWauGKU=", Context.class);
                            try {
                                if (Build.VERSION.SDK_INT >= 26) {
                                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14548Y2)).booleanValue()) {
                                        Class cls2 = Long.TYPE;
                                        b2.d("gAg/p/cQzJRjYz9LhE8cRk72DVV1Cpozf/TbzvACqLcTgM3sRjMEb3DCmwYhMmhP", "avDZD6/xoSbFYvWCy23XLncB75oD5DxKdrTKFY2O0hY=", NetworkCapabilities.class, cls2, cls2);
                                    }
                                }
                            } catch (IllegalStateException unused3) {
                            }
                            try {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
                                    b2.d("QcEEfK1PwFv2Eb+NZQ+4kWKAUUVvycYqoBzmAjBexJV/sKEjaFlajeD5MAZYWXy5", "361aY1ErIwpwsXwpamiiDSCpkl/IcdBM93dd8sW9a/Y=", List.class);
                                }
                            } catch (IllegalStateException unused4) {
                            }
                            try {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
                                    Class cls3 = Long.TYPE;
                                    b2.d("ZdMwT5n8r4APV4u4GhQlb1VCwOIVHkTm7kF7LnArEpyZnsv+C3G3q6fVFgtTcqcc", "O+vmm8flr2e7ZrTWUx/T8ClWwcEwLlJlfjM8sMGjZbg=", cls3, cls3, cls3, cls3);
                                }
                            } catch (IllegalStateException unused5) {
                            }
                            try {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14661r2)).booleanValue()) {
                                    b2.d("SKSJAjN3UKeguXyEasCGg04d/yJuUN8XZYgactMp4rfMtHcIJcD0mydl5RKvI49M", "lnMUlT0qopStslq/RfZHkyvg0xAUTVuMPsMot4SEaYA=", long[].class, Context.class, View.class);
                                }
                            } catch (IllegalStateException unused6) {
                            }
                        }
                        f9000I = b2;
                    }
                } finally {
                }
            }
        }
        return f9000I;
    }

    public static Y4 p(X4 x42, MotionEvent motionEvent, DisplayMetrics displayMetrics) {
        Method c6 = x42.c("16uR6W3k1bZ4BnJYWpDTlOvAXuv/RI3aMtmw+ik1GAP8KUG8+/FyCO/dw3r9C2K9", "t+CAjrsoEFEWDgC/oCfdqxFl31lIReQPqb6CaFb+1Y0=");
        if (c6 != null && motionEvent != null) {
            try {
            } catch (IllegalAccessException | InvocationTargetException e) {
                e = e;
            }
            try {
                return new Y4((String) c6.invoke(null, motionEvent, displayMetrics));
            } catch (InvocationTargetException e4) {
                e = e4;
                throw new Exception(e);
            }
        }
        throw new Exception();
    }

    public static ArrayList r(X4 x42, Context context, C0677g4 c0677g4) {
        long j6;
        long j7;
        int a6 = x42.a();
        ArrayList arrayList = new ArrayList();
        if (!x42.f10912p) {
            c0677g4.e();
            C1115q4.H0((C1115q4) c0677g4.f8546l, 16384L);
            return arrayList;
        }
        arrayList.add(new C0678g5(x42, c0677g4, a6, context));
        C0677g4 c0677g42 = c0677g4;
        arrayList.add(new C0766i5(x42, c0677g4, f9003L, a6));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 2));
        arrayList.add(new C0590e5(x42, c0677g42, a6, context));
        arrayList.add(new C0722h5(x42, "5kY1EQ+6snGNdZX1BEywItRy0EAwZ4DbRiPucqHAgfZR8kr75HzXIMEIf0cE9z11", "NtWyZSC7qBNyKPaXbOjRpNaZGUUAwpDpvYkB4v1ZH9M=", c0677g42, a6, 33, 3));
        arrayList.add(new C0634f5(x42, c0677g42, a6, context));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 6));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 9));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 10));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 0));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 1));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 13));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 5));
        arrayList.add(new C0722h5(x42, c0677g42, a6, 12));
        arrayList.add(new C0984n5(x42, c0677g42, a6));
        if (Build.VERSION.SDK_INT >= 24) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14548Y2)).booleanValue()) {
                C0547d5 c0547d5 = f9005N;
                long j8 = -1;
                if (c0547d5 != null) {
                    if (c0547d5.f11755d) {
                        j7 = c0547d5.f11753b - c0547d5.f11752a;
                    } else {
                        j7 = -1;
                    }
                    long j9 = c0547d5.f11754c;
                    c0547d5.f11754c = -1L;
                    j8 = j7;
                    j6 = j9;
                } else {
                    j6 = -1;
                }
                C0940m5 c0940m5 = new C0940m5(x42, c0677g42, a6, f9004M, j8, j6);
                c0677g42 = c0677g42;
                a6 = a6;
                arrayList.add(c0940m5);
            }
        }
        C1161r7 c1161r7 = AbstractC1293u7.f14542X2;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            arrayList.add(new C0722h5(x42, "0njjbCFUq6vJ1UgnErUI7KEtLgZLN7V9IJ5yZ3QtzXmjMaTjzKInpeDNakYTgh0P", "C8NIMy/t/HZjKrbJt0Xe/Cv+czK1jvEhHHQsIVfXSJE=", c0677g42, a6, 73, 11));
        }
        arrayList.add(new C0722h5(x42, "SHfJbyMgI7MrHewwYoTmYsM7CTkziBSZ0pvzhPCRWcLGoNw6AaEZWLqlKa0dpKuD", "SxHy+zpC+eGmQUPW4BYYcldQdVxiSSVnY0gIrWauGKU=", c0677g42, a6, 76, 8));
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14567b3)).booleanValue()) {
            arrayList.add(new C0722h5(x42, c0677g42, a6, 4));
        }
        return arrayList;
    }

    public static synchronized void t(Context context, boolean z5) {
        synchronized (K4.class) {
            try {
                if (!f9002K) {
                    f9003L = System.currentTimeMillis() / 1000;
                    f9000I = n(context, z5);
                    C1161r7 c1161r7 = AbstractC1293u7.f14548Y2;
                    B1.r rVar = B1.r.f441d;
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        f9004M = O4.m(context);
                    }
                    ExecutorService executorService = f9000I.f10900b;
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14554Z2)).booleanValue() && executorService != null) {
                        f9005N = C0547d5.a(context, executorService);
                    }
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
                        f9006O = new C1373w();
                    }
                    f9002K = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void u(List list) {
        ExecutorService executorService;
        if (f9000I != null && (executorService = f9000I.f10900b) != null && !list.isEmpty()) {
            try {
                executorService.invokeAll(list, ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.n2)).longValue(), TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                StringWriter stringWriter = new StringWriter();
                e.printStackTrace(new PrintWriter(stringWriter));
                stringWriter.toString();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final synchronized void a(MotionEvent motionEvent) {
        Long l2;
        try {
            if (this.f9007A) {
                o();
                this.f9007A = false;
            }
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 2) {
                    double rawX = motionEvent.getRawX();
                    double rawY = motionEvent.getRawY();
                    double d6 = rawX - this.f9025u;
                    double d7 = rawY - this.f9026v;
                    this.f9024t += Math.sqrt((d7 * d7) + (d6 * d6));
                    this.f9025u = rawX;
                    this.f9026v = rawY;
                }
            } else {
                this.f9024t = 0.0d;
                this.f9025u = motionEvent.getRawX();
                this.f9026v = motionEvent.getRawY();
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 != 1) {
                        if (action2 != 2) {
                            if (action2 == 3) {
                                this.f9020p++;
                            }
                        } else {
                            this.f9018n += motionEvent.getHistorySize() + 1;
                            Y4 m5 = m(motionEvent);
                            Long l5 = m5.f11016f;
                            if (l5 != null && m5.f11018i != null) {
                                this.f9022r = l5.longValue() + m5.f11018i.longValue() + this.f9022r;
                            }
                            if (this.f9009C != null && (l2 = m5.g) != null && m5.f11019j != null) {
                                this.f9023s = l2.longValue() + m5.f11019j.longValue() + this.f9023s;
                            }
                        }
                    } else {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        this.f9015k = obtain;
                        this.f9016l.add(obtain);
                        if (this.f9016l.size() > 6) {
                            ((MotionEvent) this.f9016l.remove()).recycle();
                        }
                        this.f9019o++;
                        this.f9021q = i(new Throwable().getStackTrace());
                    }
                } catch (T4 unused) {
                }
            } else {
                this.f9027w = motionEvent.getX();
                this.f9028x = motionEvent.getY();
                this.f9029y = motionEvent.getRawX();
                this.f9030z = motionEvent.getRawY();
                this.f9017m++;
            }
            this.f9008B = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void b(View view) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14655q2)).booleanValue()) {
            return;
        }
        if (this.f9013G == null) {
            X4 x42 = f9000I;
            this.f9013G = new ViewOnAttachStateChangeListenerC0460b5(x42.f10899a, x42.f10913q);
        }
        this.f9013G.a(view);
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final void c(StackTraceElement[] stackTraceElementArr) {
        C0922lo c0922lo;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue() && (c0922lo = this.f9010D) != null) {
            c0922lo.f13024l = new ArrayList(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String d(Context context, View view, Activity activity) {
        return q(context, null, 2, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String e(Context context) {
        char[] cArr = Z4.f11109a;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return q(context, null, 1, null, null);
        }
        throw new IllegalStateException("The caller must not be called from the UI thread.");
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final synchronized void f(int i6, int i7, int i8) {
        try {
            if (this.f9015k != null) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14622k2)).booleanValue()) {
                    o();
                } else {
                    this.f9015k.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.f9009C;
            if (displayMetrics != null) {
                float f6 = displayMetrics.density;
                this.f9015k = MotionEvent.obtain(0L, i8, 1, i6 * f6, i7 * f6, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
            } else {
                this.f9015k = null;
            }
            this.f9008B = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String g(Context context, String str, View view) {
        return q(context, str, 3, view, null);
    }

    @Override // com.google.android.gms.internal.ads.J4
    public final String h(Context context, String str, View view, Activity activity) {
        return q(context, str, 3, view, activity);
    }

    public final long i(StackTraceElement[] stackTraceElementArr) {
        Method c6 = f9000I.c("9douHjmTTjq3N4YYUdzzHaKyxIqsB5K92p8t26vKQB1HahpVak+32YHan4LmgLPE", "q6oLc2ULDKRAR1VDdX5lO9/kb0NHjx7PMACMr/7cZL8=");
        if (c6 != null && stackTraceElementArr != null) {
            try {
                return new N4((String) c6.invoke(null, stackTraceElementArr)).f9421d.longValue();
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new Exception(e);
            }
        }
        throw new Exception();
    }

    public final C0677g4 j(Context context, View view, Activity activity) {
        C0547d5 c0547d5 = f9005N;
        if (c0547d5 != null && c0547d5.f11755d) {
            c0547d5.f11753b = System.currentTimeMillis();
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
            C1373w c1373w = f9006O;
            c1373w.f15090h = c1373w.g;
            c1373w.g = SystemClock.uptimeMillis();
        }
        C0677g4 X5 = C1115q4.X();
        String str = this.f9012F;
        if (!TextUtils.isEmpty(str)) {
            X5.e();
            C1115q4.x0((C1115q4) X5.f8546l, str);
        }
        s(n(context, this.f9011E), X5, view, activity, true, context);
        return X5;
    }

    public final C0677g4 k(Context context) {
        ArrayList arrayList;
        C0547d5 c0547d5 = f9005N;
        if (c0547d5 != null && c0547d5.f11755d) {
            c0547d5.f11753b = System.currentTimeMillis();
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
            C1373w c1373w = f9006O;
            c1373w.f15086b = c1373w.f15085a;
            c1373w.f15085a = SystemClock.uptimeMillis();
        }
        C0677g4 X5 = C1115q4.X();
        String str = this.f9012F;
        if (!TextUtils.isEmpty(str)) {
            X5.e();
            C1115q4.x0((C1115q4) X5.f8546l, str);
        }
        boolean z5 = this.f9011E;
        X4 n2 = n(context, z5);
        if (n2.f10900b != null) {
            if (!z5) {
                arrayList = r(n2, context, X5);
            } else {
                int a6 = n2.a();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(r(n2, context, X5));
                arrayList2.add(new C0722h5(n2, "FLgp79R6LGLnWDio6G1XBjsjORgKSjLkdakyn5bigQludVyQtVZMhDAlppvakfKf", "oPDFFWKd1EuWWR8iem/Fb2LK/5grpy+LhaDBlMcgIHs=", X5, a6, 24, 7));
                arrayList = arrayList2;
            }
            u(arrayList);
        }
        return X5;
    }

    public final C0677g4 l(Context context, View view, Activity activity) {
        C0547d5 c0547d5 = f9005N;
        if (c0547d5 != null && c0547d5.f11755d) {
            c0547d5.f11753b = System.currentTimeMillis();
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
            f9006O.b(context, view);
        }
        C0677g4 X5 = C1115q4.X();
        X5.e();
        C1115q4.x0((C1115q4) X5.f8546l, this.f9012F);
        s(n(context, this.f9011E), X5, view, activity, false, context);
        return X5;
    }

    public final Y4 m(MotionEvent motionEvent) {
        Method c6 = f9000I.c("gYgEHbtWs2qrOou4Pi9x8/evNQKl7xufkAwk8FBwpKpll2nmAbj5wvKo77J2SETY", "/hRWEzoUI9HOo/QM2sB1bqBByMO5aBMH0t/CqMPWarY=");
        if (c6 != null && motionEvent != null) {
            try {
                return new Y4((String) c6.invoke(null, motionEvent, this.f9009C));
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new Exception(e);
            }
        }
        throw new Exception();
    }

    public final void o() {
        this.f9021q = 0L;
        this.f9017m = 0L;
        this.f9018n = 0L;
        this.f9019o = 0L;
        this.f9020p = 0L;
        this.f9022r = 0L;
        this.f9023s = 0L;
        LinkedList linkedList = this.f9016l;
        if (!linkedList.isEmpty()) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        } else {
            MotionEvent motionEvent = this.f9015k;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        this.f9015k = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String q(Context context, String str, int i6, View view, Activity activity) {
        I4 i42;
        String str2;
        int i7;
        Exception exc;
        C0677g4 c0677g4;
        int i8;
        String a6;
        int i9;
        int i10;
        int i11;
        I4 i43;
        int i12 = i6;
        long currentTimeMillis = System.currentTimeMillis();
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14632m2)).booleanValue();
        if (booleanValue) {
            if (f9000I != null) {
                i43 = f9000I.f10908l;
            } else {
                i43 = null;
            }
            i42 = i43;
            str2 = "be";
        } else {
            i42 = null;
            str2 = null;
        }
        try {
            if (i12 == 3) {
                c0677g4 = j(context, view, activity);
                try {
                    this.f9007A = true;
                    i11 = 1002;
                } catch (Exception e) {
                    exc = e;
                    i7 = 3;
                    if (booleanValue) {
                        if (i12 != i7) {
                        }
                        i42.a(i8, -1, System.currentTimeMillis() - currentTimeMillis, str2, exc);
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (c0677g4 != null) {
                    }
                    a6 = Integer.toString(5);
                    return a6;
                }
            } else if (i12 == 2) {
                c0677g4 = l(context, view, activity);
                i11 = 1008;
            } else {
                c0677g4 = k(context);
                i11 = 1000;
            }
            if (booleanValue && i42 != null) {
                try {
                    i7 = 3;
                } catch (Exception e4) {
                    e = e4;
                    i7 = 3;
                }
                try {
                    i42.a(i11, -1, System.currentTimeMillis() - currentTimeMillis, str2, null);
                } catch (Exception e6) {
                    e = e6;
                    exc = e;
                    if (booleanValue && i42 != null) {
                        if (i12 != i7) {
                            i8 = 1003;
                        } else if (i12 == 2) {
                            i8 = 1009;
                        } else {
                            i12 = 1;
                            i8 = 1001;
                        }
                        i42.a(i8, -1, System.currentTimeMillis() - currentTimeMillis, str2, exc);
                    }
                    long currentTimeMillis22 = System.currentTimeMillis();
                    if (c0677g4 != null) {
                    }
                    a6 = Integer.toString(5);
                    return a6;
                }
            } else {
                i7 = 3;
            }
        } catch (Exception e7) {
            i7 = 3;
            exc = e7;
            c0677g4 = null;
        }
        long currentTimeMillis222 = System.currentTimeMillis();
        if (c0677g4 != null) {
            try {
            } catch (Exception e8) {
                a6 = Integer.toString(7);
                if (booleanValue && i42 != null) {
                    if (i12 == i7) {
                        i10 = 1007;
                    } else if (i12 == 2) {
                        i10 = 1011;
                    } else {
                        i10 = 1005;
                    }
                    i42.a(i10, -1, System.currentTimeMillis() - currentTimeMillis222, str2, e8);
                }
            }
            if (((C1115q4) c0677g4.b()).a(null) != 0) {
                C1115q4 c1115q4 = (C1115q4) c0677g4.b();
                boolean z5 = B4.f7290a;
                a6 = B4.a(str, c1115q4.d());
                if (booleanValue && i42 != null) {
                    if (i12 == i7) {
                        i9 = 1006;
                    } else if (i12 == 2) {
                        i9 = 1010;
                    } else {
                        i9 = 1004;
                    }
                    i42.a(i9, -1, System.currentTimeMillis() - currentTimeMillis222, str2, null);
                }
                return a6;
            }
        }
        a6 = Integer.toString(5);
        return a6;
    }

    public final void s(X4 x42, C0677g4 c0677g4, View view, Activity activity, boolean z5, Context context) {
        List list;
        int i6;
        boolean z6;
        Long l2;
        int i7;
        boolean z7;
        MotionEvent motionEvent;
        int i8 = 0;
        if (!x42.f10912p) {
            c0677g4.e();
            C1115q4.H0((C1115q4) c0677g4.f8546l, 16384L);
            list = Arrays.asList(new CallableC0808j5(i8, x42, c0677g4));
        } else {
            synchronized (this) {
                try {
                    try {
                        Y4 p5 = p(x42, this.f9015k, this.f9009C);
                        Long l5 = p5.f11014c;
                        if (l5 != null) {
                            long longValue = l5.longValue();
                            c0677g4.e();
                            C1115q4.D0((C1115q4) c0677g4.f8546l, longValue);
                        }
                        Long l6 = p5.f11015d;
                        if (l6 != null) {
                            long longValue2 = l6.longValue();
                            c0677g4.e();
                            C1115q4.E0((C1115q4) c0677g4.f8546l, longValue2);
                        }
                        Long l7 = p5.e;
                        if (l7 != null) {
                            long longValue3 = l7.longValue();
                            c0677g4.e();
                            C1115q4.F0((C1115q4) c0677g4.f8546l, longValue3);
                        }
                        if (this.f9008B) {
                            Long l8 = p5.f11016f;
                            if (l8 != null) {
                                long longValue4 = l8.longValue();
                                c0677g4.e();
                                C1115q4.A((C1115q4) c0677g4.f8546l, longValue4);
                            }
                            Long l9 = p5.g;
                            if (l9 != null) {
                                long longValue5 = l9.longValue();
                                c0677g4.e();
                                C1115q4.B((C1115q4) c0677g4.f8546l, longValue5);
                            }
                        }
                    } catch (T4 unused) {
                    }
                    C0939m4 x2 = C0983n4.x();
                    if (this.f9017m > 0) {
                        DisplayMetrics displayMetrics = this.f9009C;
                        char[] cArr = Z4.f11109a;
                        if (displayMetrics != null && displayMetrics.density != 0.0f) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            long a6 = Z4.a(this.f9024t, displayMetrics);
                            x2.e();
                            C0983n4.J((C0983n4) x2.f8546l, a6);
                            long a7 = Z4.a(this.f9029y - this.f9027w, this.f9009C);
                            x2.e();
                            C0983n4.K((C0983n4) x2.f8546l, a7);
                            long a8 = Z4.a(this.f9030z - this.f9028x, this.f9009C);
                            x2.e();
                            C0983n4.L((C0983n4) x2.f8546l, a8);
                            long a9 = Z4.a(this.f9027w, this.f9009C);
                            x2.e();
                            C0983n4.O((C0983n4) x2.f8546l, a9);
                            long a10 = Z4.a(this.f9028x, this.f9009C);
                            x2.e();
                            C0983n4.P((C0983n4) x2.f8546l, a10);
                            if (this.f9008B && (motionEvent = this.f9015k) != null) {
                                long a11 = Z4.a(((this.f9027w - this.f9029y) + motionEvent.getRawX()) - this.f9015k.getX(), this.f9009C);
                                if (a11 != 0) {
                                    x2.e();
                                    C0983n4.M((C0983n4) x2.f8546l, a11);
                                }
                                long a12 = Z4.a(((this.f9028x - this.f9030z) + this.f9015k.getRawY()) - this.f9015k.getY(), this.f9009C);
                                if (a12 != 0) {
                                    x2.e();
                                    C0983n4.N((C0983n4) x2.f8546l, a12);
                                }
                            }
                        }
                    }
                    try {
                        Y4 m5 = m(this.f9015k);
                        Long l10 = m5.f11014c;
                        if (l10 != null) {
                            long longValue6 = l10.longValue();
                            x2.e();
                            C0983n4.y((C0983n4) x2.f8546l, longValue6);
                        }
                        Long l11 = m5.f11015d;
                        if (l11 != null) {
                            long longValue7 = l11.longValue();
                            x2.e();
                            C0983n4.z((C0983n4) x2.f8546l, longValue7);
                        }
                        long longValue8 = m5.e.longValue();
                        x2.e();
                        C0983n4.F((C0983n4) x2.f8546l, longValue8);
                        if (this.f9008B) {
                            Long l12 = m5.g;
                            if (l12 != null) {
                                long longValue9 = l12.longValue();
                                x2.e();
                                C0983n4.A((C0983n4) x2.f8546l, longValue9);
                            }
                            Long l13 = m5.f11016f;
                            if (l13 != null) {
                                long longValue10 = l13.longValue();
                                x2.e();
                                C0983n4.D((C0983n4) x2.f8546l, longValue10);
                            }
                            Long l14 = m5.f11017h;
                            if (l14 != null) {
                                if (l14.longValue() != 0) {
                                    i7 = 2;
                                } else {
                                    i7 = 1;
                                }
                                x2.e();
                                C0983n4.Q((C0983n4) x2.f8546l, i7);
                            }
                            long j6 = this.f9018n;
                            if (j6 > 0) {
                                DisplayMetrics displayMetrics2 = this.f9009C;
                                char[] cArr2 = Z4.f11109a;
                                if (displayMetrics2 != null && displayMetrics2.density != 0.0f) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    l2 = Long.valueOf(Math.round(this.f9023s / j6));
                                } else {
                                    l2 = null;
                                }
                                if (l2 != null) {
                                    long longValue11 = l2.longValue();
                                    x2.e();
                                    C0983n4.B((C0983n4) x2.f8546l, longValue11);
                                } else {
                                    x2.e();
                                    C0983n4.C((C0983n4) x2.f8546l);
                                }
                                long round = Math.round(this.f9022r / this.f9018n);
                                x2.e();
                                C0983n4.E((C0983n4) x2.f8546l, round);
                            }
                            Long l15 = m5.f11020k;
                            if (l15 != null) {
                                long longValue12 = l15.longValue();
                                x2.e();
                                C0983n4.H((C0983n4) x2.f8546l, longValue12);
                            }
                            Long l16 = m5.f11021l;
                            if (l16 != null) {
                                long longValue13 = l16.longValue();
                                x2.e();
                                C0983n4.G((C0983n4) x2.f8546l, longValue13);
                            }
                            Long l17 = m5.f11022m;
                            if (l17 != null) {
                                if (l17.longValue() != 0) {
                                    i6 = 2;
                                } else {
                                    i6 = 1;
                                }
                                x2.e();
                                C0983n4.R((C0983n4) x2.f8546l, i6);
                            }
                        }
                    } catch (T4 unused2) {
                    }
                    long j7 = this.f9021q;
                    if (j7 > 0) {
                        x2.e();
                        C0983n4.I((C0983n4) x2.f8546l, j7);
                    }
                    C0983n4 c0983n4 = (C0983n4) x2.b();
                    c0677g4.e();
                    C1115q4.N((C1115q4) c0677g4.f8546l, c0983n4);
                    long j8 = this.f9017m;
                    if (j8 > 0) {
                        c0677g4.e();
                        C1115q4.E((C1115q4) c0677g4.f8546l, j8);
                    }
                    long j9 = this.f9018n;
                    if (j9 > 0) {
                        c0677g4.e();
                        C1115q4.D((C1115q4) c0677g4.f8546l, j9);
                    }
                    long j10 = this.f9019o;
                    if (j10 > 0) {
                        c0677g4.e();
                        C1115q4.C((C1115q4) c0677g4.f8546l, j10);
                    }
                    long j11 = this.f9020p;
                    if (j11 > 0) {
                        c0677g4.e();
                        C1115q4.F((C1115q4) c0677g4.f8546l, j11);
                    }
                    try {
                        int size = this.f9016l.size() - 1;
                        if (size > 0) {
                            c0677g4.e();
                            C1115q4.P((C1115q4) c0677g4.f8546l);
                            for (int i9 = 0; i9 < size; i9++) {
                                Y4 p6 = p(f9000I, (MotionEvent) this.f9016l.get(i9), this.f9009C);
                                C0939m4 x5 = C0983n4.x();
                                long longValue14 = p6.f11014c.longValue();
                                x5.e();
                                C0983n4.y((C0983n4) x5.f8546l, longValue14);
                                long longValue15 = p6.f11015d.longValue();
                                x5.e();
                                C0983n4.z((C0983n4) x5.f8546l, longValue15);
                                C0983n4 c0983n42 = (C0983n4) x5.b();
                                c0677g4.e();
                                C1115q4.O((C1115q4) c0677g4.f8546l, c0983n42);
                            }
                        }
                    } catch (T4 unused3) {
                        c0677g4.e();
                        C1115q4.P((C1115q4) c0677g4.f8546l);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList();
            if (x42.f10900b != null) {
                int a13 = x42.a();
                arrayList.add(new CallableC0808j5(i8, x42, c0677g4));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 2));
                arrayList.add(new C0766i5(x42, c0677g4, f9003L, a13));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 0));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 9));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 10));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 1));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 6));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 13));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 5));
                arrayList.add(new C0722h5(x42, c0677g4, a13, 12));
                arrayList.add(new C0852k5(x42, c0677g4, a13, new Throwable().getStackTrace()));
                arrayList.add(new C0852k5(x42, c0677g4, a13, view));
                arrayList.add(new C0984n5(x42, c0677g4, a13));
                C1161r7 c1161r7 = AbstractC1293u7.f14643o2;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    arrayList.add(new C0590e5(x42, c0677g4, a13, view, activity));
                }
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14567b3)).booleanValue()) {
                    arrayList.add(new C0722h5(x42, c0677g4, a13, 4));
                }
                if (z5) {
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14655q2)).booleanValue()) {
                        arrayList.add(new C1028o5(x42, c0677g4, a13, this.f9013G));
                    }
                } else {
                    try {
                        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14661r2)).booleanValue()) {
                            arrayList.add(new C0896l5(x42, c0677g4, a13, this.f9014H, view, context));
                        }
                    } catch (IllegalStateException unused4) {
                    }
                    try {
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14667s2)).booleanValue()) {
                            arrayList.add(new C0852k5(x42, c0677g4, a13, f9006O));
                        }
                    } catch (IllegalStateException unused5) {
                    }
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14672t2)).booleanValue()) {
                        arrayList.add(new C0852k5(x42, c0677g4, a13, this.f9010D));
                    }
                }
            }
            list = arrayList;
        }
        u(list);
    }
}
