package com.luutinhit.launcher6.leftpage.widgets;

import O.C0075h;
import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.RoundedImageView;
import h4.C1796c;
import h4.InterfaceC1795b;
import j4.InterfaceC1844b;
import java.io.File;
import java.io.FilenameFilter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import k4.EnumC1870a;
import l4.AbstractC1894a;
import m4.C1964a;
import n4.RunnableC1973a;
import o4.RunnableC1991b;
import p4.C2018a;
import p4.C2019b;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public abstract class PhotoWidget extends D3.d implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: k1, reason: collision with root package name */
    public static int f18762k1 = -1;

    /* renamed from: l1, reason: collision with root package name */
    public static WeakReference f18763l1;

    /* renamed from: b1, reason: collision with root package name */
    public final int f18764b1;

    /* renamed from: c1, reason: collision with root package name */
    public RoundedImageView f18765c1;

    /* renamed from: d1, reason: collision with root package name */
    public final int f18766d1;

    /* renamed from: e1, reason: collision with root package name */
    public C1964a f18767e1;

    /* renamed from: f1, reason: collision with root package name */
    public long f18768f1;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f18769g1;
    public SharedPreferences h1;

    /* renamed from: i1, reason: collision with root package name */
    public boolean f18770i1;
    public final int[] j1;

    public PhotoWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        int i8;
        this.f18766d1 = 0;
        this.f18768f1 = 0L;
        this.f18769g1 = false;
        this.f18770i1 = false;
        this.j1 = new int[2];
        this.f18764b1 = i7;
        try {
            setGlassEnabled(false);
            if (i7 == 2) {
                i8 = R.layout.picture_app_widget_4x2;
            } else {
                i8 = R.layout.picture_app_widget_2x2;
            }
            LayoutInflater.from(context).inflate(i8, (ViewGroup) this, true);
            this.f18766d1 = getDefaultWidgetPadding();
            this.f18765c1 = (RoundedImageView) findViewById(R.id.picture_widget_content);
            T0();
        } catch (Exception unused) {
        }
    }

    public static void I0(Context context) {
        f18762k1 = -1;
        f18763l1 = null;
        context.getApplicationContext().getSharedPreferences("photo_widget_prefs", 0).edit().remove("pending_picker_widget_id").apply();
    }

    public static void J0(Context context, int i6) {
        if (context != null && i6 > 0) {
            com.luutinhit.launcherios.activity.u uVar = new com.luutinhit.launcherios.activity.u(13, new Y(context.getApplicationContext(), i6));
            f4.e eVar = AbstractC2142f.f24195b;
            AbstractC1894a.a(eVar, "scheduler is null");
            C1964a c1964a = new C1964a(new C0075h(2), new C0075h(3), 0);
            try {
                RunnableC1973a runnableC1973a = new RunnableC1973a(c1964a, uVar);
                c1964a.c(runnableC1973a);
                InterfaceC1795b b2 = eVar.b(runnableC1973a);
                C1796c c1796c = (C1796c) runnableC1973a.f23230m;
                c1796c.getClass();
                EnumC1870a.d(c1796c, b2);
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                com.bumptech.glide.d.h0(th);
                android.support.v4.media.session.i.w(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.FilenameFilter, java.lang.Object] */
    public static String K0(Context context) {
        File[] listFiles;
        if (context != null) {
            try {
                ArrayList a6 = f0.c(context).a(3);
                int size = a6.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = a6.get(i6);
                    i6++;
                    String str = (String) obj;
                    if (M0(context, str)) {
                        return str;
                    }
                }
                for (Map.Entry<String, ?> entry : e5.b.x(context).getAll().entrySet()) {
                    if (entry.getKey().startsWith("appwidget_")) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            String str2 = (String) value;
                            if (M0(context, str2)) {
                                return str2;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                File dir = new ContextWrapper(context).getDir("image", 0);
                if (dir != 0 && dir.exists() && (listFiles = dir.listFiles((FilenameFilter) new Object())) != null) {
                    for (File file : listFiles) {
                        if (file.exists() && file.length() > 0) {
                            return Uri.fromFile(file).toString();
                        }
                    }
                }
                Iterator<Map.Entry<String, ?>> it = context.getSharedPreferences("photo_widget_prefs", 0).getAll().entrySet().iterator();
                while (it.hasNext()) {
                    Object value2 = it.next().getValue();
                    if (value2 instanceof Set) {
                        for (Object obj2 : (Set) value2) {
                            if (obj2 instanceof String) {
                                String str3 = (String) obj2;
                                if (M0(context, str3)) {
                                    return str3;
                                }
                            }
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                th.getMessage();
                return null;
            }
        }
        return null;
    }

    public static boolean M0(Context context, String str) {
        if (context != null && str != null && !str.isEmpty()) {
            try {
                if (str.startsWith("content://")) {
                    Uri parse = Uri.parse(str);
                    if (parse == null || parse.getAuthority() == null) {
                        return false;
                    }
                    return true;
                }
                if (str.startsWith("file://")) {
                    str = Uri.parse(str).getPath();
                }
                if (str != null) {
                    File file = new File(str);
                    if (file.exists() && file.length() > 0) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void P0(Context context, int i6, int i7) {
        int g;
        if (context != null && i6 > 0 && i7 > 0 && i6 != i7) {
            f0 c6 = f0.c(context);
            if (i6 > 0 && i7 > 0 && i6 != i7) {
                c6.j(context, i6);
                if (c6.g(i7) <= 0 && (g = c6.g(i6)) > 0) {
                    SQLiteDatabase writableDatabase = c6.getWritableDatabase();
                    writableDatabase.beginTransaction();
                    try {
                        writableDatabase.execSQL("INSERT OR REPLACE INTO widget_photos (widget_id, idx, uri) SELECT ?, idx, uri FROM widget_photos WHERE widget_id = ?", new Object[]{Integer.valueOf(i7), Integer.valueOf(i6)});
                        writableDatabase.execSQL("INSERT OR REPLACE INTO widget_meta (widget_id, photo_count) VALUES (?, ?)", new Object[]{Integer.valueOf(i7), Integer.valueOf(g)});
                        writableDatabase.setTransactionSuccessful();
                        c6.f18862k.add(Integer.valueOf(i7));
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
            }
        }
    }

    public static Uri R0(Uri uri) {
        String documentId;
        try {
            if ("com.android.providers.media.documents".equals(uri.getAuthority()) && (documentId = DocumentsContract.getDocumentId(uri)) != null) {
                String[] split = documentId.split(":");
                if (split.length == 2 && "image".equals(split[0])) {
                    return ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(split[1]));
                }
                return null;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void S0(int i6, Context context, String str) {
        e5.b.x(context).edit().putString("appwidget_" + i6, str).apply();
    }

    private int getSamplePhotoResId() {
        if (this.f18764b1 == 2) {
            return R.drawable.sample_photo_4x2;
        }
        return R.drawable.sample_photo_widget;
    }

    @Override // D3.d
    public final void C0() {
        RoundedImageView roundedImageView;
        if (!q0() && (roundedImageView = this.f18765c1) != null) {
            roundedImageView.setGlassEdgeEnabled(Launcher.isUseLiquidGlass);
        }
    }

    public final void L0(Context context, final boolean z5) {
        final String str;
        if (context != null && this.f18765c1 != null) {
            if (q0()) {
                O0(context);
                return;
            }
            final Context applicationContext = context.getApplicationContext();
            final int widgetId = getWidgetId();
            Object tag = this.f18765c1.getTag();
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                str = null;
            }
            final long j6 = this.f18768f1 + 1;
            this.f18768f1 = j6;
            C1964a c1964a = this.f18767e1;
            if (c1964a != null && !c1964a.e()) {
                C1964a c1964a2 = this.f18767e1;
                c1964a2.getClass();
                EnumC1870a.a(c1964a2);
            }
            this.f18767e1 = null;
            C2019b P5 = new C2018a(new Callable() { // from class: com.luutinhit.launcher6.leftpage.widgets.a0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String K02;
                    int g;
                    Cursor rawQuery;
                    String str2;
                    int i6 = PhotoWidget.f18762k1;
                    Context context2 = applicationContext;
                    f0 c6 = f0.c(context2);
                    ArrayList arrayList = new ArrayList();
                    int i7 = widgetId;
                    if (i7 > 0) {
                        c6.j(context2, i7);
                        boolean z6 = z5;
                        String str3 = str;
                        if (z6 && str3 == null) {
                            if (i7 > 0) {
                                str2 = (String) c6.f18863l.get(Integer.valueOf(i7));
                            } else {
                                str2 = null;
                            }
                            str3 = str2;
                        }
                        arrayList = new ArrayList();
                        if (i7 > 0 && (g = c6.g(i7)) > 0) {
                            SQLiteDatabase readableDatabase = c6.getReadableDatabase();
                            if (g <= 6) {
                                try {
                                    rawQuery = readableDatabase.rawQuery("SELECT uri FROM widget_photos WHERE widget_id = ?", new String[]{String.valueOf(i7)});
                                    while (rawQuery.moveToNext()) {
                                        try {
                                            String string = rawQuery.getString(0);
                                            if (string != null && !string.isEmpty()) {
                                                arrayList.add(string);
                                            }
                                        } finally {
                                        }
                                    }
                                    rawQuery.close();
                                } catch (Exception unused) {
                                }
                                if (arrayList.size() > 1 && str3 != null && arrayList.remove(str3)) {
                                    Collections.shuffle(arrayList, ThreadLocalRandom.current());
                                    arrayList.add(str3);
                                } else {
                                    Collections.shuffle(arrayList, ThreadLocalRandom.current());
                                }
                            } else {
                                LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet(12);
                                ThreadLocalRandom current = ThreadLocalRandom.current();
                                while (linkedHashSet.size() < 6) {
                                    linkedHashSet.add(Integer.valueOf(current.nextInt(g)));
                                }
                                StringBuilder sb = new StringBuilder();
                                String[] strArr = new String[linkedHashSet.size() + 1];
                                strArr[0] = String.valueOf(i7);
                                int i8 = 1;
                                for (Integer num : linkedHashSet) {
                                    if (i8 > 1) {
                                        sb.append(',');
                                    }
                                    sb.append('?');
                                    strArr[i8] = String.valueOf(num);
                                    i8++;
                                }
                                try {
                                    rawQuery = readableDatabase.rawQuery("SELECT uri FROM widget_photos WHERE widget_id = ? AND idx IN (" + ((Object) sb) + ")", strArr);
                                    while (rawQuery.moveToNext()) {
                                        try {
                                            String string2 = rawQuery.getString(0);
                                            if (string2 != null && !string2.isEmpty()) {
                                                arrayList.add(string2);
                                            }
                                        } finally {
                                        }
                                    }
                                    rawQuery.close();
                                } catch (Exception unused2) {
                                }
                                if (arrayList.size() > 1 && str3 != null && arrayList.remove(str3)) {
                                    Collections.shuffle(arrayList, current);
                                    arrayList.add(str3);
                                } else {
                                    Collections.shuffle(arrayList, current);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = c6.a(6);
                    }
                    if (arrayList.isEmpty() && (K02 = PhotoWidget.K0(context2)) != null && !K02.isEmpty()) {
                        arrayList.add(K02);
                    }
                    return arrayList;
                }
            }).P(AbstractC2142f.f24195b);
            g4.e a6 = g4.b.a();
            C1964a c1964a3 = new C1964a(new InterfaceC1844b() { // from class: com.luutinhit.launcher6.leftpage.widgets.b0
                @Override // j4.InterfaceC1844b
                public final void f(Object obj) {
                    List list = (List) obj;
                    PhotoWidget photoWidget = PhotoWidget.this;
                    photoWidget.f18767e1 = null;
                    long j7 = photoWidget.f18768f1;
                    long j8 = j6;
                    if (j8 == j7 && photoWidget.f18765c1 != null) {
                        if (list.isEmpty()) {
                            photoWidget.O0(photoWidget.getContext());
                        } else if (list.size() != 1 || !((String) list.get(0)).equals(str) || photoWidget.f18765c1.getDrawable() == null) {
                            photoWidget.N0(photoWidget.getContext(), widgetId, list, 0, j8);
                        }
                    }
                }
            }, new B3.o(this, 3), 1);
            try {
                P5.N(new RunnableC1991b(c1964a3, a6, 1));
                this.f18767e1 = c1964a3;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
    }

    public final void N0(Context context, int i6, List list, int i7, long j6) {
        Activity activity;
        Z0.k kVar;
        int[] iArr = this.j1;
        if (j6 == this.f18768f1 && context != null && this.f18765c1 != null) {
            if (i7 >= list.size()) {
                O0(context);
                return;
            }
            Context context2 = context;
            while (true) {
                if (context2 instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context2;
                    if (context2 instanceof Activity) {
                        activity = (Activity) context2;
                        break;
                    }
                    context2 = contextWrapper.getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity == null || (!activity.isDestroyed() && !activity.isFinishing())) {
                String str = (String) list.get(i7);
                if (str != null && !str.isEmpty()) {
                    try {
                        Drawable drawable = this.f18765c1.getDrawable();
                        Q0(context, iArr);
                        boolean q02 = q0();
                        com.bumptech.glide.l lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(context.getApplicationContext()).q(Uri.parse(str)).x(iArr[0], iArr[1])).d()).o(X0.a.f4034l)).F(q02);
                        if (q02) {
                            kVar = Z0.k.f4259c;
                        } else {
                            kVar = Z0.k.f4261f;
                        }
                        com.bumptech.glide.l U5 = ((com.bumptech.glide.l) ((com.bumptech.glide.l) lVar.i(kVar)).k()).U(new e0(this, j6, i7, list, context, i6, str));
                        if (drawable != null) {
                            U5 = (com.bumptech.glide.l) U5.y(drawable);
                        }
                        U5.S(this.f18765c1);
                        return;
                    } catch (Exception unused) {
                        N0(context, i6, list, i7 + 1, j6);
                        return;
                    }
                }
                N0(context, i6, list, i7 + 1, j6);
            }
        }
    }

    public final void O0(Context context) {
        RoundedImageView roundedImageView;
        Z0.k kVar;
        if (context != null && (roundedImageView = this.f18765c1) != null) {
            roundedImageView.setTag(null);
            int samplePhotoResId = getSamplePhotoResId();
            int[] iArr = this.j1;
            Q0(context, iArr);
            boolean q02 = q0();
            try {
                com.bumptech.glide.l lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(context.getApplicationContext()).r(Integer.valueOf(samplePhotoResId)).x(iArr[0], iArr[1])).d()).o(X0.a.f4034l)).F(q02);
                if (q02) {
                    kVar = Z0.k.f4259c;
                } else {
                    kVar = Z0.k.f4261f;
                }
                ((com.bumptech.glide.l) ((com.bumptech.glide.l) lVar.i(kVar)).k()).S(this.f18765c1);
            } catch (Throwable unused) {
                this.f18765c1.setImageResource(samplePhotoResId);
            }
        }
    }

    public final void Q0(Context context, int[] iArr) {
        int max;
        int width = getWidth();
        int height = getHeight();
        if (this.f18764b1 == 2) {
            if (width > 0 && height > 0) {
                iArr[0] = width;
                iArr[1] = height;
                return;
            } else {
                int max2 = Math.max(480, context.getResources().getDisplayMetrics().widthPixels - (this.f18766d1 * 2));
                iArr[0] = max2;
                iArr[1] = Math.max(240, max2 / 2);
                return;
            }
        }
        int i6 = (context.getResources().getDisplayMetrics().widthPixels - (this.f18766d1 * 2)) / 2;
        if (width > 0 && height > 0) {
            max = Math.max(width, height);
        } else {
            max = Math.max(i6, 320);
        }
        iArr[0] = max;
        iArr[1] = max;
    }

    public final void T0() {
        int i6;
        RoundedImageView roundedImageView = this.f18765c1;
        if (roundedImageView != null) {
            if (o0()) {
                i6 = R.drawable.round_rect_qsb_dark;
            } else {
                i6 = R.drawable.round_rect_widget_white;
            }
            roundedImageView.setBackgroundResource(i6);
        }
        x0(this.f18764b1, this.f18765c1, false, this.f18766d1);
        RoundedImageView roundedImageView2 = this.f18765c1;
        if (roundedImageView2 != null) {
            roundedImageView2.setGlassEdgeEnabled(Launcher.isUseLiquidGlass);
        }
    }

    public int getTargetWidgetId() {
        return getWidgetId();
    }

    @Override // D3.y
    public final void i0() {
        if (!q0()) {
            L0(getContext(), true);
        }
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        RoundedImageView roundedImageView;
        if (z5 && (roundedImageView = this.f18765c1) != null) {
            roundedImageView.setGlassEdgeEnabled(Launcher.isUseLiquidGlass);
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Context context;
        super.onAttachedToWindow();
        F0();
        T0();
        if (!q0() && !this.f18770i1) {
            if (getContext() != null) {
                context = getContext().getApplicationContext();
            } else {
                context = null;
            }
            if (context != null) {
                if (this.h1 == null) {
                    this.h1 = e5.b.x(context);
                }
                this.h1.registerOnSharedPreferenceChangeListener(this);
                this.f18770i1 = true;
            }
        }
        if (this.f898Q0 <= 0) {
            getWidgetId();
        }
        RoundedImageView roundedImageView = this.f18765c1;
        if (roundedImageView != null && roundedImageView.getDrawable() == null) {
            L0(getContext(), false);
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SharedPreferences sharedPreferences;
        if (this.f18770i1 && (sharedPreferences = this.h1) != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this);
            this.f18770i1 = false;
        }
        this.f18768f1++;
        C1964a c1964a = this.f18767e1;
        if (c1964a != null && !c1964a.e()) {
            C1964a c1964a2 = this.f18767e1;
            c1964a2.getClass();
            EnumC1870a.a(c1964a2);
        }
        this.f18767e1 = null;
        if (q0() && this.f18765c1 != null) {
            try {
                com.bumptech.glide.c.g(getContext().getApplicationContext()).n(this.f18765c1);
            } catch (Throwable unused) {
            }
            this.f18765c1.setImageDrawable(null);
            this.f18765c1.setTag(null);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        RoundedImageView roundedImageView = (RoundedImageView) findViewById(R.id.picture_widget_content);
        this.f18765c1 = roundedImageView;
        if (roundedImageView != null) {
            T0();
            this.f18765c1.setOnClickListener(new C3.b(11, this));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18764b1, i6, i7);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("preference_liquid_glass".equals(str)) {
            Launcher.isUseLiquidGlass = sharedPreferences.getBoolean("preference_liquid_glass", com.bumptech.glide.e.L(getContext()));
            RoundedImageView roundedImageView = this.f18765c1;
            if (roundedImageView != null) {
                roundedImageView.setGlassEdgeEnabled(Launcher.isUseLiquidGlass);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        RoundedImageView roundedImageView;
        super.onSizeChanged(i6, i7, i8, i9);
        if (i8 == 0 && i9 == 0 && i6 > 0 && i7 > 0 && (roundedImageView = this.f18765c1) != null && roundedImageView.getDrawable() == null && this.f18765c1.getTag() == null && this.f18767e1 == null) {
            L0(getContext(), false);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        if (i6 == 0) {
            RoundedImageView roundedImageView = this.f18765c1;
            if (roundedImageView != null) {
                if (this.f18769g1 || (roundedImageView.getDrawable() == null && this.f18767e1 == null)) {
                    boolean z5 = this.f18769g1;
                    this.f18769g1 = false;
                    L0(getContext(), z5);
                    return;
                }
                return;
            }
            return;
        }
        if ((getParent() instanceof C1553a2) && this.f18768f1 > 0) {
            this.f18769g1 = true;
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        RoundedImageView roundedImageView = this.f18765c1;
        if (roundedImageView != null) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 8);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            roundedImageView.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }

    @Override // D3.d
    public final void v0(boolean z5) {
        RoundedImageView roundedImageView;
        if (!z5 && ((roundedImageView = this.f18765c1) == null || roundedImageView.getDrawable() != null)) {
            return;
        }
        L0(getContext(), false);
    }
}
