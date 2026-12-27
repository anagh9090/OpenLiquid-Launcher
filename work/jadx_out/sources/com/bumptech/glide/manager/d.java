package com.bumptech.glide.manager;

import I2.F;
import a1.InterfaceC0151a;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.FolderIcon;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.r3;
import com.luutinhit.launcher6.util.BadgeTextView;
import g1.C1749B;
import g1.InterfaceC1750C;
import h4.InterfaceC1795b;
import i0.InterfaceC1820a;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.logging.Level;
import l.MenuC1884k;
import p0.InterfaceC2002b;
import t1.InterfaceC2122a;

/* loaded from: classes.dex */
public final class d implements q, o, f4.f, r3, e2.b, e2.c, g1.o, InterfaceC1750C, f5.g, h3.j, InterfaceC1820a, l.v, InterfaceC2002b, InterfaceC2122a {

    /* renamed from: l, reason: collision with root package name */
    public static d f6851l;

    /* renamed from: m, reason: collision with root package name */
    public static d f6852m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6853k;

    public /* synthetic */ d(int i6) {
        this.f6853k = i6;
    }

    public static int l(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            if (intValue < 500) {
                return 2;
            }
            return 3;
        }
        if (intValue < 900) {
            return 4;
        }
        if (intValue < 1000) {
            return 5;
        }
        return 6;
    }

    @Override // f4.f
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // f5.g
    public void b(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(l(level), "EventBus", str);
        }
    }

    @Override // com.bumptech.glide.manager.o
    public com.bumptech.glide.o build(com.bumptech.glide.c cVar, j jVar, q qVar, Context context) {
        return new com.bumptech.glide.o(cVar, jVar, qVar, context);
    }

    @Override // e2.c
    public F d(Context context, String str, e2.b bVar) {
        F f6 = new F();
        f6.f1553a = bVar.g(context, str);
        int i6 = 1;
        int j6 = bVar.j(context, str, true);
        f6.f1554b = j6;
        int i7 = f6.f1553a;
        if (i7 == 0) {
            i7 = 0;
            if (j6 == 0) {
                i6 = 0;
                f6.f1555c = i6;
                return f6;
            }
        }
        if (i7 >= j6) {
            i6 = -1;
        }
        f6.f1555c = i6;
        return f6;
    }

    @Override // p0.InterfaceC2002b
    public void f(int i6, Serializable serializable) {
        if (i6 != 6 && i6 != 7 && i6 != 8) {
            return;
        }
    }

    @Override // e2.b
    public int g(Context context, String str) {
        return e2.d.a(context, str);
    }

    @Override // com.luutinhit.launcher6.r3
    public boolean h(AbstractC1584i1 abstractC1584i1, View view, FolderIcon folderIcon) {
        if (abstractC1584i1 != null && (abstractC1584i1 instanceof W2) && (view instanceof BubbleTextView)) {
            int i6 = ((W2) abstractC1584i1).f18369w;
            BadgeTextView badgeTextView = ((BubbleTextView) view).j1;
            if (i6 > 0) {
                badgeTextView.setBadgeCount(i6);
                badgeTextView.setVisibility(0);
            } else {
                badgeTextView.setVisibility(8);
            }
        }
        return false;
    }

    @Override // h3.j
    public boolean i(h3.k kVar, h3.k kVar2, int i6, int i7, int i8) {
        if (kVar.f21668c.f21659b == 1) {
            return true;
        }
        return false;
    }

    @Override // e2.b
    public int j(Context context, String str, boolean z5) {
        return e2.d.d(context, str, z5);
    }

    @Override // i0.InterfaceC1820a
    public CharSequence k(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return listPreference.f6357k.getString(R.string.not_set);
    }

    @Override // t1.InterfaceC2122a
    public Object p() {
        return new ArrayList();
    }

    @Override // l.v
    public boolean q(MenuC1884k menuC1884k) {
        return false;
    }

    @Override // g1.InterfaceC1750C
    public void r(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        switch (this.f6853k) {
            case 11:
                mediaMetadataRetriever.setDataSource(new C1749B((ByteBuffer) obj));
                return;
            default:
                mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                return;
        }
    }

    @Override // g1.InterfaceC1750C
    public void s(MediaExtractor mediaExtractor, Object obj) {
        switch (this.f6853k) {
            case 11:
                mediaExtractor.setDataSource(new C1749B((ByteBuffer) obj));
                return;
            default:
                mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                return;
        }
    }

    @Override // f5.g
    public void t(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            Log.println(l(level), "EventBus", str + "\n" + Log.getStackTraceString(th));
        }
    }

    @Override // g1.o
    public void y() {
    }

    @Override // f4.f
    public void c(InterfaceC1795b interfaceC1795b) {
    }

    @Override // f4.f
    public void onError(Throwable th) {
    }

    @Override // l.v
    public void e(MenuC1884k menuC1884k, boolean z5) {
    }

    @Override // g1.o
    public void m(InterfaceC0151a interfaceC0151a, Bitmap bitmap) {
    }
}
