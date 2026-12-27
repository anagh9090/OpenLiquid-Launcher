package com.luutinhit.launcherios.activity;

import P4.C0096d;
import P4.C0104l;
import a1.C0156f;
import android.content.ContentResolver;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RenderNode;
import android.location.Location;
import android.net.Uri;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.location.LocationResult;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Launcher;
import d1.C1702B;
import d1.C1703C;
import d1.C1705E;
import d1.C1708b;
import d1.C1709c;
import d1.C1710d;
import d1.InterfaceC1704D;
import g1.C1762k;
import g1.InterfaceC1763l;
import h4.C1796c;
import h4.InterfaceC1795b;
import h5.C1810n;
import h5.InterfaceC1799c;
import h5.InterfaceC1802f;
import i2.AbstractBinderC1824a;
import j4.InterfaceC1843a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import l.C1877d;
import l.MenuC1884k;
import l.ViewOnKeyListenerC1878e;
import l4.AbstractC1894a;
import m.InterfaceC1925l0;
import m.InterfaceC1928n;
import m2.C1949a;
import m2.C1951c;
import p0.InterfaceC2002b;
import r2.InterfaceC2092a;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;
import w3.j0;

/* loaded from: classes.dex */
public final class u implements f4.b, d1.t, X0.b, InterfaceC1704D, InterfaceC1763l, InterfaceC2092a, InterfaceC1802f, V1.h, InterfaceC1925l0, InterfaceC1928n, V1.k, InterfaceC2002b, m3.q, P.q {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20089k;

    /* renamed from: l, reason: collision with root package name */
    public Object f20090l;

    public /* synthetic */ u(int i6, Object obj) {
        this.f20089k = i6;
        this.f20090l = obj;
    }

    @Override // m3.q
    public boolean A() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [j2.g, i2.a, android.os.IBinder] */
    @Override // V1.k
    public void D(Object obj, Object obj2) {
        j2.h hVar = (j2.h) obj;
        m2.g gVar = new m2.g((r2.g) obj2);
        hVar.o();
        C1951c c1951c = (C1951c) this.f20090l;
        ?? abstractBinderC1824a = new AbstractBinderC1824a("com.google.android.gms.location.internal.ISettingsCallbacks", 1);
        abstractBinderC1824a.f21874l = gVar;
        j2.e eVar = (j2.e) hVar.u();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(eVar.f15111m);
        int i6 = j2.j.f21889a;
        obtain.writeInt(1);
        c1951c.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(abstractBinderC1824a);
        obtain.writeString(null);
        eVar.U2(obtain, 63);
    }

    @Override // m3.q
    public long E() {
        DragLayer dragLayer;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l;
        Launcher launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer != null && dragLayer.isBackdropTarget(sharedPreferencesOnSharedPreferenceChangeListenerC2135e)) {
            return dragLayer.getEffectiveBackdropGeneration();
        }
        return 0L;
    }

    @Override // m3.q
    public boolean G() {
        DragLayer dragLayer;
        Launcher launcher = ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l).f24154Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (Launcher.isUseLiquidGlass) {
            SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 && dragLayer != null && dragLayer.isBackdropTarget(sharedPreferencesOnSharedPreferenceChangeListenerC2135e) && !dragLayer.isRecordingBackdrop() && dragLayer.hasValidFolderBackdropNode()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // f4.b
    public void a(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        LabelChangeActivity labelChangeActivity = (LabelChangeActivity) this.f20090l;
        if (!labelChangeActivity.isFinishing() && !labelChangeActivity.isDestroyed()) {
            E3.p pVar = labelChangeActivity.f19804N;
            pVar.f1167o = arrayList;
            pVar.f();
            labelChangeActivity.f19801K.setVisibility(8);
            labelChangeActivity.F();
        }
    }

    @Override // g1.InterfaceC1763l
    public long b(long j6) {
        if (j6 < 0) {
            return 0L;
        }
        long j7 = j6;
        while (j7 > 0) {
            InputStream inputStream = (InputStream) this.f20090l;
            long skip = inputStream.skip(j7);
            if (skip > 0) {
                j7 -= skip;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                j7--;
            }
        }
        return j6 - j7;
    }

    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        ((LabelChangeActivity) this.f20090l).f19803M.a(interfaceC1795b);
    }

    @Override // f4.b
    public void d() {
        LabelChangeActivity labelChangeActivity = (LabelChangeActivity) this.f20090l;
        if (!labelChangeActivity.isFinishing() && !labelChangeActivity.isDestroyed()) {
            Toast.makeText(labelChangeActivity, R.string.start_ios_launcher_firstly, 1).show();
            labelChangeActivity.f19801K.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // X0.b
    public boolean e(Object obj, File file, X0.i iVar) {
        InputStream inputStream = (InputStream) obj;
        C0156f c0156f = (C0156f) this.f20090l;
        byte[] bArr = (byte[]) c0156f.d(65536, byte[].class);
        boolean z5 = false;
        ?? r22 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        r22 = -1;
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        Log.isLoggable("StreamEncoder", 3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        c0156f.h(bArr);
                        r22 = fileOutputStream;
                        return z5;
                    } catch (Throwable th) {
                        th = th;
                        r22 = fileOutputStream2;
                        if (r22 != 0) {
                            try {
                                r22.close();
                            } catch (IOException unused3) {
                            }
                        }
                        c0156f.h(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                c0156f.h(bArr);
                z5 = true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused5) {
        }
        return z5;
    }

    @Override // p0.InterfaceC2002b
    public void f(int i6, Serializable serializable) {
        if (i6 == 6 || i6 == 7 || i6 == 8) {
        }
        ((ProfileInstallReceiver) this.f20090l).setResultCode(i6);
    }

    @Override // P.q
    public boolean g(View view) {
        int width;
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f20090l;
        boolean z5 = false;
        if (!swipeDismissBehavior.s(view)) {
            return false;
        }
        WeakHashMap weakHashMap = O.S.f2213a;
        if (view.getLayoutDirection() == 1) {
            z5 = true;
        }
        int i6 = swipeDismissBehavior.f16053c;
        if ((i6 == 0 && z5) || (i6 == 1 && !z5)) {
            width = -view.getWidth();
        } else {
            width = view.getWidth();
        }
        O.S.i(width, view);
        view.setAlpha(0.0f);
        return true;
    }

    @Override // d1.InterfaceC1704D
    public com.bumptech.glide.load.data.e h(Uri uri) {
        return new com.bumptech.glide.load.data.b(1, uri, (ContentResolver) this.f20090l);
    }

    @Override // m3.q
    public View i() {
        Launcher launcher = ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l).f24154Q0;
        if (launcher != null) {
            return launcher.getDragLayer();
        }
        return null;
    }

    @Override // m.InterfaceC1925l0
    public void j(MenuC1884k menuC1884k, l.m mVar) {
        ((ViewOnKeyListenerC1878e) this.f20090l).f22155p.removeCallbacksAndMessages(menuC1884k);
    }

    @Override // h5.InterfaceC1802f
    public void k(InterfaceC1799c interfaceC1799c, h5.M m5) {
        I4.d.f(interfaceC1799c, "call");
        boolean c6 = m5.f21756a.c();
        C0096d c0096d = (C0096d) this.f20090l;
        if (c6) {
            Object obj = m5.f21757b;
            if (obj == null) {
                Object cast = C1810n.class.cast(interfaceC1799c.l().e.get(C1810n.class));
                if (cast != null) {
                    StringBuilder sb = new StringBuilder("Response from ");
                    Method method = ((C1810n) cast).f21787a;
                    Class<?> declaringClass = method.getDeclaringClass();
                    if (declaringClass != null) {
                        sb.append(declaringClass.getName());
                        sb.append('.');
                        sb.append(method.getName());
                        sb.append(" was null but response body type was declared as non-null");
                        c0096d.d(com.bumptech.glide.e.s(new NullPointerException(sb.toString())));
                        return;
                    }
                    IllegalStateException illegalStateException = new IllegalStateException("method.declaringClass".concat(" must not be null"));
                    I4.d.h(illegalStateException, I4.d.class.getName());
                    throw illegalStateException;
                }
                NullPointerException nullPointerException = new NullPointerException();
                I4.d.h(nullPointerException, I4.d.class.getName());
                throw nullPointerException;
            }
            c0096d.d(obj);
            return;
        }
        c0096d.d(com.bumptech.glide.e.s(new C0104l(m5)));
    }

    @Override // g1.InterfaceC1763l
    public short m() {
        int read = ((InputStream) this.f20090l).read();
        if (read != -1) {
            return (short) read;
        }
        throw new C1762k();
    }

    @Override // V1.h
    public void n(m2.h hVar) {
        Location location;
        hVar.getClass();
        List list = ((LocationResult) this.f20090l).f16037k;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        ((r2.g) hVar.f22687l).f23886a.j(location);
        ((C1949a) hVar.f22688m).d(hVar);
    }

    @Override // g1.InterfaceC1763l
    public int o() {
        return (m() << 8) | m();
    }

    @Override // f4.b
    public void onError(Throwable th) {
        LabelChangeActivity labelChangeActivity = (LabelChangeActivity) this.f20090l;
        if (!labelChangeActivity.isFinishing() && !labelChangeActivity.isDestroyed()) {
            int i6 = LabelChangeActivity.f19800O;
            labelChangeActivity.getClass();
            j0.A(labelChangeActivity);
            Toast.makeText(labelChangeActivity, R.string.start_ios_launcher_firstly, 1).show();
            labelChangeActivity.finish();
        }
    }

    @Override // r2.InterfaceC2092a
    public Object p(r2.l lVar) {
        g2.g gVar = (g2.g) this.f20090l;
        if (!lVar.f() && !lVar.f23898d) {
            Exception c6 = lVar.c();
            if (c6 instanceof U1.d) {
                int i6 = ((U1.d) c6).f3535k.f7100k;
                if (i6 != 43001 && i6 != 43002 && i6 != 43003 && i6 != 17) {
                    if (i6 == 43000) {
                        Exception exc = new Exception("Failed to get app set ID due to an internal error. Please try again later.");
                        r2.l lVar2 = new r2.l();
                        lVar2.g(exc);
                        return lVar2;
                    }
                    if (i6 == 15) {
                        Exception exc2 = new Exception("The operation to get app set ID timed out. Please try again later.");
                        r2.l lVar3 = new r2.l();
                        lVar3.g(exc2);
                        return lVar3;
                    }
                    return lVar;
                }
                return ((g2.e) gVar.f21505m).h();
            }
            return lVar;
        }
        return lVar;
    }

    @Override // m.InterfaceC1925l0
    public void q(MenuC1884k menuC1884k, l.m mVar) {
        ViewOnKeyListenerC1878e viewOnKeyListenerC1878e = (ViewOnKeyListenerC1878e) this.f20090l;
        C1877d c1877d = null;
        viewOnKeyListenerC1878e.f22155p.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC1878e.f22157r;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                if (menuC1884k == ((C1877d) arrayList.get(i6)).f22139b) {
                    break;
                } else {
                    i6++;
                }
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 == -1) {
            return;
        }
        int i7 = i6 + 1;
        if (i7 < arrayList.size()) {
            c1877d = (C1877d) arrayList.get(i7);
        }
        viewOnKeyListenerC1878e.f22155p.postAtTime(new F1.c(this, c1877d, mVar, menuC1884k, 19, false), menuC1884k, SystemClock.uptimeMillis() + 200);
    }

    @Override // m3.q
    public Bitmap r() {
        Launcher launcher = ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l).f24154Q0;
        if (launcher == null) {
            return null;
        }
        Bitmap blurGlassWallpaper = launcher.getBlurGlassWallpaper();
        if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
            return blurGlassWallpaper;
        }
        if (((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l).f24154Q0.getBlurWallpaperProvider() == null) {
            return null;
        }
        return ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l).f24154Q0.getBlurWallpaperProvider().g;
    }

    @Override // g1.InterfaceC1763l
    public int s(int i6, byte[] bArr) {
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6 && (i8 = ((InputStream) this.f20090l).read(bArr, i7, i6 - i7)) != -1) {
            i7 += i8;
        }
        if (i7 == 0 && i8 == -1) {
            throw new C1762k();
        }
        return i7;
    }

    @Override // m3.q
    public float t() {
        return ((SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l).f24179t1;
    }

    public void u(f4.a aVar) {
        C1796c c1796c = new C1796c(AbstractC1894a.f22334a);
        aVar.c(c1796c);
        try {
            ((InterfaceC1843a) this.f20090l).run();
            if (!c1796c.e()) {
                aVar.d();
            }
        } catch (Throwable th) {
            com.bumptech.glide.d.h0(th);
            if (!c1796c.e()) {
                aVar.onError(th);
            } else {
                android.support.v4.media.session.i.w(th);
            }
        }
    }

    @Override // d1.t
    public d1.s w(d1.y yVar) {
        switch (this.f20089k) {
            case 1:
                return new C1710d(1, (C1702B) this.f20090l);
            case 2:
                return new C1709c((Resources) this.f20090l, C1703C.f21046b);
            default:
                return new C1705E(this);
        }
    }

    @Override // m3.q
    public RenderNode y() {
        DragLayer dragLayer;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f20090l;
        Launcher launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer == null || !dragLayer.isBackdropTarget(sharedPreferencesOnSharedPreferenceChangeListenerC2135e) || dragLayer.isRecordingBackdrop()) {
            return null;
        }
        return dragLayer.getEffectiveBackdropNode();
    }

    @Override // h5.InterfaceC1802f
    public void z(InterfaceC1799c interfaceC1799c, Throwable th) {
        I4.d.f(interfaceC1799c, "call");
        ((C0096d) this.f20090l).d(com.bumptech.glide.e.s(th));
    }

    public u(int i6) {
        this.f20089k = i6;
        switch (i6) {
            case 5:
                return;
            case 15:
                this.f20090l = new C1708b(17);
                return;
            default:
                this.f20090l = new C1702B(7);
                return;
        }
    }
}
