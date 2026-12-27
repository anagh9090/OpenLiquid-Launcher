package com.google.android.gms.internal.ads;

import K1.C0064a;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import m3.C1956d;
import p.BinderC1995c;
import p.C1998f;

/* renamed from: com.google.android.gms.internal.ads.kd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0867kd extends AbstractBinderC1423x5 implements InterfaceC0911ld {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f12798k = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        d2.b bVar;
        InterfaceC0781id interfaceC0781id = null;
        r2 = null;
        C1956d c1956d = null;
        View view = null;
        switch (i6) {
            case 1:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                C1087pd c1087pd = (C1087pd) AbstractC1467y5.a(parcel, C1087pd.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    if (queryLocalInterface instanceof InterfaceC0781id) {
                        interfaceC0781id = (InterfaceC0781id) queryLocalInterface;
                    } else {
                        interfaceC0781id = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                ((K1.g) this).T2(A22, c1087pd, interfaceC0781id);
                parcel2.writeNoException();
                return true;
            case 2:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                K1.g gVar = (K1.g) this;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O6)).booleanValue()) {
                    MotionEvent motionEvent = (MotionEvent) d2.b.U2(A23);
                    C0345Pb c0345Pb = gVar.f1928s;
                    if (c0345Pb != null) {
                        view = c0345Pb.f9712k;
                    }
                    int[] iArr = new int[2];
                    if (view != null) {
                        view.getLocationOnScreen(iArr);
                    }
                    gVar.f1929t = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
                    if (motionEvent.getAction() == 0) {
                        gVar.f1930u = gVar.f1929t;
                    }
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    Point point = gVar.f1929t;
                    obtain.setLocation(point.x, point.y);
                    gVar.f1923n.f9146b.a(obtain);
                    obtain.recycle();
                }
                parcel2.writeNoException();
                return true;
            case 3:
                d2.b.A2(parcel.readStrongBinder());
                d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 4:
                d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                ArrayList createTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC0327Mb G32 = AbstractBinderC0321Lb.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                ((K1.g) this).L3(createTypedArrayList, A24, G32, false);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList createTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC0327Mb G33 = AbstractBinderC0321Lb.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                ((K1.g) this).K3(createTypedArrayList2, A25, G33, false);
                parcel2.writeNoException();
                return true;
            case 7:
                C0345Pb c0345Pb2 = (C0345Pb) AbstractC1467y5.a(parcel, C0345Pb.CREATOR);
                AbstractC1467y5.b(parcel);
                K1.g gVar2 = (K1.g) this;
                gVar2.f1928s = c0345Pb2;
                gVar2.f1925p.b(1);
                parcel2.writeNoException();
                return true;
            case 8:
                InterfaceC1722a A26 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                K1.g gVar3 = (K1.g) this;
                C1161r7 c1161r7 = AbstractC1293u7.E8;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    C1161r7 c1161r72 = AbstractC1293u7.M6;
                    SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                    if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
                        gVar3.J3();
                    }
                    WebView webView = (WebView) d2.b.U2(A26);
                    if (webView == null) {
                        E1.k.e("The webView cannot be null.");
                    } else {
                        webView.addJavascriptInterface(new C0064a(webView, gVar3.f1923n, gVar3.f1931v, gVar3.f1932w, gVar3.f1924o, gVar3.f1920P), "gmaSdk");
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.O8)).booleanValue()) {
                            A1.r.f67A.g.f15162k.incrementAndGet();
                        }
                        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
                            gVar3.J3();
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList createTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC1722a A27 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC0327Mb G34 = AbstractBinderC0321Lb.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                ((K1.g) this).L3(createTypedArrayList3, A27, G34, true);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList createTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                InterfaceC1722a A28 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC0327Mb G35 = AbstractBinderC0321Lb.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                ((K1.g) this).K3(createTypedArrayList4, A28, G35, true);
                parcel2.writeNoException();
                return true;
            case 11:
                InterfaceC1722a A29 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC1722a A210 = d2.b.A2(parcel.readStrongBinder());
                String readString = parcel.readString();
                InterfaceC1722a A211 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                K1.g gVar4 = (K1.g) this;
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.P8)).booleanValue()) {
                    bVar = new d2.b(null);
                } else {
                    Context context = (Context) d2.b.U2(A29);
                    C1998f c1998f = (C1998f) d2.b.U2(A210);
                    D7 d7 = (D7) d2.b.U2(A211);
                    C0846k c0846k = gVar4.f1919O;
                    c0846k.getClass();
                    if (context != null) {
                        if (!TextUtils.isEmpty(readString)) {
                            if (c1998f != null) {
                                c0846k.f12734j = context;
                                c0846k.f12732h = readString;
                                D7 d72 = new D7(c0846k, d7);
                                c0846k.f12731f = d72;
                                BinderC1995c binderC1995c = new BinderC1995c(d72);
                                a.d dVar = c1998f.f23387a;
                                try {
                                    if (dVar.X2(binderC1995c)) {
                                        c1956d = new C1956d(dVar, binderC1995c, c1998f.f23388b);
                                    }
                                } catch (RemoteException unused) {
                                }
                                c0846k.g = c1956d;
                                if (c1956d == null) {
                                    E1.k.e("CustomTabsClient failed to create new session.");
                                }
                                if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
                                    K1.s sVar = gVar4.f1920P;
                                    synchronized (sVar) {
                                        sVar.c(true);
                                        sVar.c(false);
                                    }
                                }
                                bVar = new d2.b((C1956d) c0846k.g);
                            } else {
                                throw new IllegalArgumentException("CustomTabsClient parameter is null");
                            }
                        } else {
                            throw new IllegalArgumentException("Origin parameter is empty or null");
                        }
                    } else {
                        throw new IllegalArgumentException("App Context parameter is null");
                    }
                }
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, bVar);
                return true;
            default:
                return false;
        }
    }
}
