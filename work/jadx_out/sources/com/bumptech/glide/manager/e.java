package com.bumptech.glide.manager;

import I2.F;
import Z0.z;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import androidx.fragment.app.B;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.FolderIcon;
import com.luutinhit.launcher6.N1;
import com.luutinhit.launcher6.P0;
import com.luutinhit.launcher6.r3;
import com.luutinhit.launcher6.util.BadgeTextView;
import d1.C1701A;
import d1.C1715i;
import d1.y;
import g1.InterfaceC1750C;
import g2.AbstractC1766a;
import g2.C1767b;
import i0.InterfaceC1820a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.logging.Level;
import k1.C1857b;
import k1.C1861f;
import p0.InterfaceC2002b;
import w0.InterfaceC2174a;
import w0.InterfaceC2175b;
import x0.C2228h;

/* loaded from: classes.dex */
public class e implements i, q, r3, d1.t, e2.c, f5.g, InterfaceC1750C, V1.k, InterfaceC1820a, V1.h, X0.l, InterfaceC2002b, N1, InterfaceC2174a {

    /* renamed from: l, reason: collision with root package name */
    public static e f6854l;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6855k;

    public /* synthetic */ e(int i6) {
        this.f6855k = i6;
    }

    public static CookieManager m() {
        boolean z5;
        A1.r rVar = A1.r.f67A;
        J j6 = rVar.f70c;
        int myUid = Process.myUid();
        if (myUid != 0 && myUid != 1000) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            return null;
        }
        try {
            return CookieManager.getInstance();
        } catch (Throwable th) {
            E1.k.f();
            rVar.g.h("ApiLevelUtil.getCookieManager", th);
            return null;
        }
    }

    public int B(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
    }

    @Override // V1.k
    public void D(Object obj, Object obj2) {
        g2.c cVar = (g2.c) ((C1767b) obj).u();
        android.support.v4.media.session.d dVar = new android.support.v4.media.session.d((r2.g) obj2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        int i6 = AbstractC1766a.f21492a;
        obtain.writeInt(1);
        android.support.v4.media.session.i.d0(obtain, android.support.v4.media.session.i.b0(obtain, 20293));
        obtain.writeStrongBinder(dVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            cVar.f21493k.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // f5.g
    public void b(Level level, String str) {
        System.out.println("[" + level + "] " + str);
    }

    @Override // e2.c
    public F d(Context context, String str, e2.b bVar) {
        int j6;
        switch (this.f6855k) {
            case 7:
                F f6 = new F();
                int j7 = bVar.j(context, str, true);
                f6.f1554b = j7;
                if (j7 != 0) {
                    f6.f1555c = 1;
                } else {
                    int g = bVar.g(context, str);
                    f6.f1553a = g;
                    if (g != 0) {
                        f6.f1555c = -1;
                    }
                }
                return f6;
            default:
                F f7 = new F();
                int g5 = bVar.g(context, str);
                f7.f1553a = g5;
                int i6 = 1;
                int i7 = 0;
                if (g5 != 0) {
                    j6 = bVar.j(context, str, false);
                    f7.f1554b = j6;
                } else {
                    j6 = bVar.j(context, str, true);
                    f7.f1554b = j6;
                }
                int i8 = f7.f1553a;
                if (i8 == 0) {
                    if (j6 == 0) {
                        i6 = 0;
                        f7.f1555c = i6;
                        return f7;
                    }
                } else {
                    i7 = i8;
                }
                if (i7 >= j6) {
                    i6 = -1;
                }
                f7.f1555c = i6;
                return f7;
        }
    }

    @Override // X0.b
    public boolean e(Object obj, File file, X0.i iVar) {
        try {
            s1.b.d(((C1861f) ((C1857b) ((z) obj).get()).f21962k.f671b).f21977a.f3800d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }

    @Override // com.luutinhit.launcher6.r3
    public boolean h(AbstractC1584i1 abstractC1584i1, View view, FolderIcon folderIcon) {
        if ((abstractC1584i1 instanceof P0) && (view instanceof FolderIcon)) {
            BubbleTextView bubbleTextView = ((FolderIcon) view).f16892W0;
            int i6 = ((P0) abstractC1584i1).f18369w;
            BadgeTextView badgeTextView = bubbleTextView.j1;
            if (i6 > 0) {
                badgeTextView.setBadgeCount(i6);
                badgeTextView.setVisibility(0);
            } else {
                badgeTextView.setVisibility(8);
            }
        }
        return false;
    }

    @Override // w0.InterfaceC2174a
    public InterfaceC2175b j(V0.b bVar) {
        return new C2228h((Context) bVar.f3637l, (String) bVar.f3638m, (com.google.android.gms.ads.internal.util.p) bVar.f3639n, bVar.f3636k);
    }

    @Override // i0.InterfaceC1820a
    public CharSequence k(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return editTextPreference.f6357k.getString(R.string.not_set);
    }

    @Override // X0.l
    public int l(X0.i iVar) {
        return 1;
    }

    @Override // V1.h
    public /* bridge */ /* synthetic */ void n(m2.h hVar) {
        hVar.getClass();
    }

    public boolean q(Activity activity, Configuration configuration) {
        return false;
    }

    @Override // g1.InterfaceC1750C
    public void r(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // g1.InterfaceC1750C
    public void s(MediaExtractor mediaExtractor, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // f5.g
    public void t(Level level, String str, Throwable th) {
        System.out.println("[" + level + "] " + str);
        th.printStackTrace(System.out);
    }

    public Intent u(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("app_package", activity.getPackageName());
        intent.putExtra("app_uid", activity.getApplicationInfo().uid);
        return intent;
    }

    public int v(Context context, TelephonyManager telephonyManager) {
        return 3;
    }

    @Override // d1.t
    public d1.s w(y yVar) {
        return new C1701A(yVar.b(C1715i.class, InputStream.class), 1);
    }

    public boolean y(Context context) {
        return false;
    }

    public int z(AudioManager audioManager) {
        return 0;
    }

    public e(m mVar, B b2) {
        this.f6855k = 1;
    }

    @Override // com.luutinhit.launcher6.N1
    public void i() {
    }

    @Override // com.luutinhit.launcher6.N1
    public void p() {
    }

    private final void c(Object obj) {
    }

    public void A(Activity activity) {
    }

    @Override // com.bumptech.glide.manager.i
    public void a(FragmentActivity fragmentActivity) {
    }

    @Override // com.luutinhit.launcher6.N1
    public void g(boolean z5) {
    }

    @Override // com.luutinhit.launcher6.N1
    public void o(float f6) {
    }

    public void x(Context context) {
    }

    @Override // p0.InterfaceC2002b
    public void f(int i6, Serializable serializable) {
    }
}
