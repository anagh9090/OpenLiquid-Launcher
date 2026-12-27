package com.luutinhit.launcher6;

import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.google.android.renderscript.R;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import r0.AbstractC2079n;

/* loaded from: classes.dex */
public final class l3 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f18440c;

    /* renamed from: d, reason: collision with root package name */
    public final X0 f18441d;
    public final com.luutinhit.launcher6.compat.r e;

    /* renamed from: f, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.c f18442f;
    public final h3 g;

    /* renamed from: h, reason: collision with root package name */
    public final int f18443h;

    /* renamed from: j, reason: collision with root package name */
    public final Handler f18445j;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f18438a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Set f18439b = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: i, reason: collision with root package name */
    public final H2 f18444i = new H2();

    /* JADX WARN: Type inference failed for: r5v3, types: [r0.n, com.luutinhit.launcher6.h3] */
    public l3(Context context, X0 x02) {
        Context applicationContext = context.getApplicationContext();
        this.f18440c = applicationContext;
        this.f18441d = x02;
        this.f18442f = com.luutinhit.launcher6.compat.c.f(applicationContext);
        this.e = com.luutinhit.launcher6.compat.r.e(applicationContext);
        this.g = new AbstractC2079n(applicationContext, "widgetpreviews.db", 4, "shortcut_and_widget_previews");
        this.f18445j = new Handler(LauncherModel.f17119A.getLooper());
        this.f18443h = applicationContext.getResources().getDimensionPixelSize(R.dimen.profile_badge_margin);
    }

    public final Bitmap a(Launcher launcher, C1561c2 c1561c2, int i6, Bitmap bitmap, int[] iArr) {
        int i7;
        Drawable drawable;
        boolean z5;
        Bitmap bitmap2;
        int i8;
        int i9;
        float f6;
        int i10;
        int i11;
        int i12;
        Bitmap bitmap3;
        C1561c2 c1561c22;
        com.luutinhit.launcher6.compat.c cVar;
        Bitmap bitmap4 = bitmap;
        Objects.toString(launcher);
        Objects.toString(c1561c2);
        Objects.toString(bitmap4);
        if (i6 < 0) {
            i7 = Integer.MAX_VALUE;
        } else {
            i7 = i6;
        }
        int i13 = ((AppWidgetProviderInfo) c1561c2).previewImage;
        com.luutinhit.launcher6.compat.c cVar2 = this.f18442f;
        if (i13 != 0) {
            drawable = cVar2.k(c1561c2);
            if (drawable != null) {
                drawable = c(drawable);
            } else {
                Integer.toHexString(((AppWidgetProviderInfo) c1561c2).previewImage);
                Objects.toString(((AppWidgetProviderInfo) c1561c2).provider);
            }
        } else {
            drawable = null;
        }
        if (drawable != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i14 = c1561c2.f17850l;
        int i15 = c1561c2.f17851m;
        Context context = this.f18440c;
        if (z5) {
            i8 = drawable.getIntrinsicWidth();
            i9 = drawable.getIntrinsicHeight();
            bitmap2 = null;
        } else {
            Resources resources = context.getResources();
            Resources.Theme theme = context.getTheme();
            ThreadLocal threadLocal = G.n.f1239a;
            Bitmap bitmap5 = ((BitmapDrawable) resources.getDrawable(R.drawable.widget_tile, theme)).getBitmap();
            int width = bitmap5.getWidth() * i14;
            int height = bitmap5.getHeight() * i15;
            bitmap2 = bitmap5;
            i8 = width;
            i9 = height;
        }
        if (iArr != null) {
            iArr[0] = i8;
        }
        int i16 = this.f18443h;
        if (i8 > i7) {
            f6 = (i7 - (i16 * 2)) / i8;
        } else {
            f6 = 1.0f;
        }
        if (f6 != 1.0f) {
            i8 = (int) (i8 * f6);
            i9 = (int) (i9 * f6);
        }
        if (i8 <= 0 || i9 <= 0) {
            Resources resources2 = context.getResources();
            Resources.Theme theme2 = context.getTheme();
            ThreadLocal threadLocal2 = G.n.f1239a;
            bitmap2 = ((BitmapDrawable) resources2.getDrawable(R.drawable.widget_tile, theme2)).getBitmap();
            i8 = bitmap2.getWidth() * i14;
            i9 = bitmap2.getHeight() * i15;
        }
        Canvas canvas = new Canvas();
        if (bitmap4 == null) {
            bitmap4 = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
            canvas.setBitmap(bitmap4);
            i10 = 0;
        } else {
            canvas.setBitmap(bitmap4);
            i10 = 0;
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        int width2 = (bitmap4.getWidth() - i8) / 2;
        if (z5) {
            drawable.setBounds(width2, i10, width2 + i8, i9);
            drawable.draw(canvas);
            c1561c22 = c1561c2;
            bitmap3 = bitmap4;
            i12 = i16;
            cVar = cVar2;
        } else {
            Paint paint = new Paint();
            paint.setFilterBitmap(true);
            if (launcher != null && launcher.getDeviceProfile() != null) {
                i11 = launcher.getDeviceProfile().f17776G;
            } else {
                Rect rect = f3.f18250a;
                i11 = T1.b().e.f18282h;
            }
            i12 = i16;
            bitmap3 = bitmap4;
            Rect rect2 = new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            float width3 = bitmap2.getWidth() * f6;
            float height2 = bitmap2.getHeight() * f6;
            RectF rectF = new RectF(0.0f, 0.0f, width3, height2);
            float f7 = width2;
            int i17 = 0;
            while (i17 < i14) {
                int i18 = i17;
                float f8 = height2;
                int i19 = 0;
                float f9 = 0.0f;
                while (i19 < i15) {
                    rectF.offsetTo(f7, f9);
                    canvas.drawBitmap(bitmap2, rect2, rectF, paint);
                    i19++;
                    f9 += f8;
                }
                i17 = i18 + 1;
                f7 += width3;
                height2 = f8;
            }
            float f10 = height2;
            float f11 = i11;
            float min = Math.min(Math.min(i8, i9) / ((((int) (0.25f * f11)) * 2) + i11), f6);
            try {
                c1561c22 = c1561c2;
                cVar = cVar2;
                try {
                    Drawable i20 = cVar.i(c1561c22, this.f18441d);
                    if (i20 != null) {
                        Drawable c6 = c(i20);
                        float f12 = f11 * min;
                        int i21 = ((int) ((width3 - f12) / 2.0f)) + width2;
                        int i22 = (int) ((f10 - f12) / 2.0f);
                        int i23 = (int) f12;
                        c6.setBounds(i21, i22, i21 + i23, i23 + i22);
                        c6.draw(canvas);
                    }
                } catch (Resources.NotFoundException unused) {
                }
            } catch (Resources.NotFoundException unused2) {
                c1561c22 = c1561c2;
                cVar = cVar2;
            }
            canvas.setBitmap(null);
        }
        return cVar.e(c1561c22, bitmap3, Math.min(bitmap3.getWidth(), i8 + i12), Math.min(bitmap3.getHeight(), i9 + i12));
    }

    public final long[] b(String str) {
        long[] jArr;
        synchronized (this.f18438a) {
            jArr = (long[]) this.f18438a.get(str);
            if (jArr == null) {
                jArr = new long[2];
                try {
                    PackageInfo packageInfo = this.f18440c.getPackageManager().getPackageInfo(str, 0);
                    jArr[0] = packageInfo.versionCode;
                    jArr[1] = packageInfo.lastUpdateTime;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                this.f18438a.put(str, jArr);
            }
        }
        return jArr;
    }

    public final Drawable c(Drawable drawable) {
        Objects.toString(drawable);
        try {
            return (Drawable) this.f18444i.submit(new g3(drawable)).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } catch (ExecutionException e4) {
            throw new RuntimeException(e4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r8 == null) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap d(k3 k3Var, Bitmap bitmap, j3 j3Var) {
        Cursor cursor;
        byte[] blob;
        Objects.toString(k3Var);
        Objects.toString(bitmap);
        Objects.toString(j3Var);
        Cursor cursor2 = null;
        try {
            cursor = this.g.i("componentName = ? AND profileId = ? AND size = ?", new String[]{"preview_bitmap"}, new String[]{k3Var.f24799a.flattenToString(), Long.toString(this.e.f(k3Var.f24800b)), k3Var.f18423d});
        } catch (SQLException unused) {
            cursor = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
        } catch (SQLException unused2) {
        } catch (Throwable th2) {
            th = th2;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (j3Var.isCancelled()) {
            if (cursor != null) {
                cursor.close();
                return null;
            }
            return null;
        }
        if (cursor.moveToNext() && (blob = cursor.getBlob(0)) != null && !j3Var.isCancelled()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inBitmap = bitmap;
            try {
                try {
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(blob, 0, blob.length, options);
                    cursor.close();
                    return decodeByteArray;
                } catch (IllegalArgumentException unused3) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        synchronized (this.f18439b) {
                            this.f18439b.add(bitmap);
                        }
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inMutable = true;
                    Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(blob, 0, blob.length, options2);
                    cursor.close();
                    return decodeByteArray2;
                }
            } catch (Throwable unused4) {
                cursor.close();
                return null;
            }
        }
        cursor.close();
        return null;
    }

    public final void e(String str, com.luutinhit.launcher6.compat.q qVar, long j6) {
        Objects.toString(qVar);
        synchronized (this.f18438a) {
            this.f18438a.remove(str);
        }
        this.g.b("packageName = ? AND profileId = ?", new String[]{str, Long.toString(j6)});
    }
}
