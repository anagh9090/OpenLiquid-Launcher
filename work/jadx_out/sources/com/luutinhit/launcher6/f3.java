package com.luutinhit.launcher6;

import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.PaintDrawable;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcherios.LauncherIOSApplication;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class f3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Rect f18250a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public static final Canvas f18251b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f18252c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f18253d;
    public static final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f18254f;
    public static final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f18255h;

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f18256i;

    /* renamed from: j, reason: collision with root package name */
    public static final boolean f18257j;

    /* renamed from: k, reason: collision with root package name */
    public static final boolean f18258k;

    /* renamed from: l, reason: collision with root package name */
    public static final boolean f18259l;

    /* renamed from: m, reason: collision with root package name */
    public static final boolean f18260m;

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f18261n;

    /* renamed from: o, reason: collision with root package name */
    public static final ThreadPoolExecutor f18262o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile Boolean f18263p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile Boolean f18264q;

    /* renamed from: r, reason: collision with root package name */
    public static final AtomicBoolean f18265r;

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f18266s;

    static {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Canvas canvas = new Canvas();
        f18251b = canvas;
        f18252c = Pattern.compile("^[\\s|\\p{javaSpaceChar}]*(.*)[\\s|\\p{javaSpaceChar}]*$");
        canvas.setDrawFilter(new PaintFlagsDrawFilter(4, 2));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            z5 = true;
        } else {
            z5 = false;
        }
        f18253d = z5;
        if (i6 >= 25) {
            z6 = true;
        } else {
            z6 = false;
        }
        e = z6;
        if (i6 >= 24) {
            z7 = true;
        } else {
            z7 = false;
        }
        f18254f = z7;
        if (i6 >= 30) {
            z8 = true;
        } else {
            z8 = false;
        }
        g = z8;
        if (i6 >= 23) {
            z9 = true;
        } else {
            z9 = false;
        }
        f18255h = z9;
        if (i6 >= 33) {
            z10 = true;
        } else {
            z10 = false;
        }
        f18256i = z10;
        if (i6 >= 34) {
            z11 = true;
        } else {
            z11 = false;
        }
        f18257j = z11;
        f18258k = true;
        f18259l = true;
        f18260m = true;
        f18261n = true;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f18262o = new ThreadPoolExecutor(availableProcessors + 1, (availableProcessors * 2) + 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        f18263p = null;
        f18264q = null;
        f18265r = new AtomicBoolean(false);
        f18266s = Pattern.compile("(\\d+)");
    }

    public static boolean A() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                P.d.u();
                P.d.h();
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    public static boolean B(Context context, Intent intent) {
        String packageName;
        ApplicationInfo applicationInfo;
        ActivityInfo activityInfo;
        PackageManager packageManager = context.getPackageManager();
        ComponentName component = intent.getComponent();
        if (component == null) {
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 65536);
            if (resolveActivity != null && (activityInfo = resolveActivity.activityInfo) != null) {
                packageName = activityInfo.packageName;
            } else {
                packageName = null;
            }
        } else {
            packageName = component.getPackageName();
        }
        if (packageName != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                    if ((applicationInfo.flags & 1) != 0) {
                        return true;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static boolean C(ViewGroup viewGroup, float f6, float f7, float f8) {
        float f9 = -f8;
        if (f6 >= f9 && f7 >= f9 && f6 < viewGroup.getWidth() + f8 && f7 < viewGroup.getHeight() + f8) {
            return true;
        }
        return false;
    }

    public static void D(Context context) {
        if (!LauncherIOSApplication.b(context)) {
            w3.j0.d(context.getApplicationContext(), false, true);
        } else {
            new Handler(LauncherModel.f17119A.getLooper()).postDelayed(new d3(context, 0), 250L);
        }
    }

    public static int E(String str) {
        if (!TextUtils.isEmpty(str) && str.length() <= 6) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    public static void F(View view, float f6) {
        if (view != null && !Float.isNaN(f6) && !Float.isInfinite(f6)) {
            view.setScaleX(f6);
        }
    }

    public static void G(View view, float f6) {
        if (view != null && !Float.isNaN(f6) && !Float.isInfinite(f6)) {
            view.setScaleY(f6);
        }
    }

    public static void H(ViewGroup viewGroup, int i6) {
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt instanceof ViewGroup) {
                H((ViewGroup) childAt, i6);
            } else if ((childAt instanceof TextView) && childAt.getId() != R.id.action_back && childAt.getId() != R.id.calendar_day_in_week) {
                ((TextView) childAt).setTextColor(i6);
            }
        }
    }

    public static boolean I(Launcher launcher, Intent intent, int i6) {
        try {
            launcher.startActivityForResult(intent, i6);
            return true;
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(launcher, R.string.activity_not_found, 0).show();
            return false;
        } catch (SecurityException unused2) {
            Toast.makeText(launcher, R.string.activity_not_found, 0).show();
            Objects.toString(intent);
            return false;
        } catch (Throwable unused3) {
            Toast.makeText(launcher, R.string.activity_not_found, 0).show();
            Objects.toString(intent);
            return false;
        }
    }

    public static String J(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return f18252c.matcher(charSequence).replaceAll("$1");
    }

    public static int a(int i6, int i7) {
        int i8 = (i6 >>> 24) & 255;
        if (i8 == 0) {
            return i7;
        }
        if (i8 >= 255) {
            return i6;
        }
        int i9 = 255 - i8;
        int i10 = ((((i7 >>> 16) & 255) * i9) + (((i6 >>> 16) & 255) * i8)) / 255;
        int i11 = ((((i7 >>> 8) & 255) * i9) + (((i6 >>> 8) & 255) * i8)) / 255;
        return (-16777216) | (i10 << 16) | (i11 << 8) | ((((i7 & 255) * i9) + ((i6 & 255) * i8)) / 255);
    }

    public static Bitmap b(Bitmap bitmap, float f6) {
        Objects.toString(bitmap);
        if (bitmap == null) {
            return null;
        }
        try {
            try {
                return Toolkit.INSTANCE.blur(Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * f6), Math.round(bitmap.getHeight() * f6), false), (int) 6.0f);
            } catch (Throwable unused) {
                return com.bumptech.glide.d.V(Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * f6), Math.round(f6 * bitmap.getHeight()), true), (int) 6.0f);
            }
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static int c(int i6, String str) {
        int glCreateShader = GLES20.glCreateShader(i6);
        if (glCreateShader == 0) {
            return 0;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            GLES20.glDeleteShader(glCreateShader);
            return 0;
        }
        return glCreateShader;
    }

    public static Bitmap d(D3.y yVar) {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                Bitmap[] bitmapArr = {null};
                new Handler(Looper.getMainLooper()).post(new D3.n(bitmapArr, yVar, countDownLatch, 3));
                try {
                    countDownLatch.await();
                    Objects.toString(bitmapArr[0]);
                    return bitmapArr[0];
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } else if (yVar.getWindowToken() != null && yVar.getVisibility() == 0) {
                int width = yVar.getWidth();
                int height = yVar.getHeight();
                if (width > 0 && height > 0) {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Drawable background = yVar.getBackground();
                    if (background != null) {
                        background.setBounds(0, 0, width, height);
                        background.draw(canvas);
                    }
                    yVar.draw(canvas);
                    return createBitmap;
                }
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static String e(AbstractCollection abstractCollection) {
        Locale locale = Locale.ENGLISH;
        return AbstractC1854a.o("_id IN (", TextUtils.join(", ", abstractCollection), ")");
    }

    public static Bitmap f(Context context, Bitmap bitmap) {
        int i6 = T1.b().e.f18282h;
        if (i6 == bitmap.getWidth() && i6 == bitmap.getHeight()) {
            return bitmap;
        }
        return i(new BitmapDrawable(context.getResources(), bitmap), context);
    }

    public static Bitmap g(Context context, String str, String str2) {
        try {
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(str);
            if (resourcesForApplication != null) {
                return i(resourcesForApplication.getDrawableForDensity(resourcesForApplication.getIdentifier(str2, null, null), T1.b().e.f18283i), context);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static Bitmap h(Cursor cursor, int i6, Context context) {
        byte[] blob = cursor.getBlob(i6);
        try {
            return f(context, BitmapFactory.decodeByteArray(blob, 0, blob.length));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Bitmap i(Drawable drawable, Context context) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        int i6;
        int i7;
        Bitmap createBitmap;
        Canvas canvas = f18251b;
        synchronized (canvas) {
            try {
                int i8 = T1.b().e.f18282h;
                if (drawable instanceof PaintDrawable) {
                    PaintDrawable paintDrawable = (PaintDrawable) drawable;
                    paintDrawable.setIntrinsicWidth(i8);
                    paintDrawable.setIntrinsicHeight(i8);
                } else if ((drawable instanceof BitmapDrawable) && (bitmap = (bitmapDrawable = (BitmapDrawable) drawable).getBitmap()) != null && bitmap.getDensity() == 0) {
                    bitmapDrawable.setTargetDensity(context.getResources().getDisplayMetrics());
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                    float f6 = intrinsicWidth / intrinsicHeight;
                    if (intrinsicWidth > intrinsicHeight) {
                        i7 = (int) (i8 / f6);
                        i6 = i8;
                    } else if (intrinsicHeight > intrinsicWidth) {
                        i6 = (int) (i8 * f6);
                        i7 = i8;
                    }
                    createBitmap = Bitmap.createBitmap(i8, i8, Bitmap.Config.ARGB_8888);
                    canvas.setBitmap(createBitmap);
                    int i9 = (i8 - i6) / 2;
                    int i10 = (i8 - i7) / 2;
                    if (Build.VERSION.SDK_INT < 26 && androidx.appcompat.app.p.x(drawable)) {
                        android.support.v4.media.session.i.j(canvas, drawable, i8, i8);
                        canvas.setBitmap(null);
                        return createBitmap;
                    }
                    Rect rect = f18250a;
                    rect.set(drawable.getBounds());
                    drawable.setBounds(i9, i10, i6 + i9, i7 + i10);
                    canvas.save();
                    float f7 = i8 / 2.0f;
                    canvas.scale(1.0f, 1.0f, f7, f7);
                    drawable.draw(canvas);
                    canvas.restore();
                    drawable.setBounds(rect);
                    canvas.setBitmap(null);
                    return createBitmap;
                }
                i6 = i8;
                i7 = i6;
                createBitmap = Bitmap.createBitmap(i8, i8, Bitmap.Config.ARGB_8888);
                canvas.setBitmap(createBitmap);
                int i92 = (i8 - i6) / 2;
                int i102 = (i8 - i7) / 2;
                if (Build.VERSION.SDK_INT < 26) {
                }
                Rect rect2 = f18250a;
                rect2.set(drawable.getBounds());
                drawable.setBounds(i92, i102, i6 + i92, i7 + i102);
                canvas.save();
                float f72 = i8 / 2.0f;
                canvas.scale(1.0f, 1.0f, f72, f72);
                drawable.draw(canvas);
                canvas.restore();
                drawable.setBounds(rect2);
                canvas.setBitmap(null);
                return createBitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bitmap j(Drawable drawable, com.luutinhit.launcher6.compat.q qVar, Context context) {
        Bitmap i6 = i(drawable, context);
        if (f18258k && qVar != null && !com.luutinhit.launcher6.compat.q.b().equals(qVar)) {
            Drawable userBadgedIcon = context.getPackageManager().getUserBadgedIcon(new BitmapDrawable((Resources) null, i6), qVar.f17880a);
            i6 = userBadgedIcon instanceof BitmapDrawable ? ((BitmapDrawable) userBadgedIcon).getBitmap() : i(userBadgedIcon, context);
        }
        if (i6 == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26 && androidx.appcompat.app.p.x(drawable)) {
            return i6;
        }
        return t(context, i6);
    }

    public static int k(String str, String str2) {
        int c6;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (c6 = c(35633, str)) == 0) {
            return 0;
        }
        int c7 = c(35632, str2);
        if (c7 == 0) {
            GLES20.glDeleteShader(c6);
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram == 0) {
            GLES20.glDeleteShader(c6);
            GLES20.glDeleteShader(c7);
            return 0;
        }
        GLES20.glAttachShader(glCreateProgram, c6);
        GLES20.glAttachShader(glCreateProgram, c7);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        GLES20.glDeleteShader(c6);
        GLES20.glDeleteShader(c7);
        if (iArr[0] == 0) {
            GLES20.glDeleteProgram(glCreateProgram);
            return 0;
        }
        return glCreateProgram;
    }

    public static Bitmap l(Context context, int i6, int i7, int i8, float f6) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeResource(context.getResources(), i6);
        } catch (Throwable unused) {
            bitmap = null;
        }
        try {
            try {
                return m(bitmap, i7, i8, f6);
            } catch (Throwable unused2) {
                return BitmapFactory.decodeResource(context.getResources(), i6);
            }
        } catch (Throwable unused3) {
            return null;
        }
    }

    public static Bitmap m(Bitmap bitmap, int i6, int i7, float f6) {
        try {
            if (i6 < bitmap.getWidth() || i7 < bitmap.getHeight()) {
                bitmap = Bitmap.createScaledBitmap(bitmap, i6, i7, true);
            }
            Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Rect rect = new Rect(0, 0, i6, i7);
            RectF rectF = new RectF(rect);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(-1);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawARGB(0, 0, 0, 0);
            canvas.drawRoundRect(rectF, f6, f6, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, rect, rect, paint);
            return createBitmap;
        } catch (Throwable unused) {
            return bitmap;
        }
    }

    public static Bitmap n(GradientDrawable gradientDrawable) {
        Bitmap createBitmap;
        Objects.toString(gradientDrawable);
        try {
            if (gradientDrawable.getIntrinsicWidth() > 0 && gradientDrawable.getIntrinsicHeight() > 0) {
                createBitmap = Bitmap.createBitmap(gradientDrawable.getIntrinsicWidth(), gradientDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                gradientDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                gradientDrawable.draw(canvas);
                return createBitmap;
            }
            createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            gradientDrawable.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
            gradientDrawable.draw(canvas2);
            return createBitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static int o(String str) {
        String group;
        int E5;
        int E6;
        int E7;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (!lowerCase.contains("swiftshader") && !lowerCase.contains("llvmpipe") && !lowerCase.contains("softpipe")) {
                boolean contains = lowerCase.contains("adreno");
                Pattern pattern = f18266s;
                if (contains) {
                    Matcher matcher = pattern.matcher(lowerCase.substring(lowerCase.indexOf("adreno")));
                    if (matcher.find() && (E7 = E(matcher.group(1))) >= 0) {
                        if (E7 < 800) {
                            if (E7 >= 700) {
                                if (E7 < 730) {
                                    return 0;
                                }
                            } else if (E7 >= 600) {
                                if (E7 < 650 && E7 != 640 && E7 != 630) {
                                    return 0;
                                }
                            } else if (E7 >= 500) {
                                if (E7 != 540) {
                                    if (E7 > 509) {
                                        return 0;
                                    }
                                    return -1;
                                }
                            } else {
                                return -1;
                            }
                        }
                    } else {
                        return 0;
                    }
                } else if (!lowerCase.contains("immortalis")) {
                    if (lowerCase.contains("xclipse")) {
                        Matcher matcher2 = pattern.matcher(lowerCase.substring(lowerCase.indexOf("xclipse")));
                        if (!matcher2.find() || (E6 = E(matcher2.group(1))) < 0 || E6 < 920) {
                            return 0;
                        }
                    } else if (lowerCase.contains("mali")) {
                        if (!lowerCase.contains("mali-t") && !lowerCase.contains("mali-4") && !lowerCase.contains("mali-2")) {
                            int indexOf = lowerCase.indexOf("mali-g");
                            if (indexOf >= 0) {
                                Matcher matcher3 = pattern.matcher(lowerCase.substring(indexOf));
                                if (matcher3.find() && (E5 = E((group = matcher3.group(1)))) >= 0 && group != null) {
                                    if (group.length() >= 3) {
                                        if (E5 < 710) {
                                            if (E5 >= 510) {
                                                return 0;
                                            }
                                            return -1;
                                        }
                                    } else if (E5 < 76) {
                                        if (E5 != 31 && E5 != 51) {
                                            return 0;
                                        }
                                        return -1;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return -1;
                        }
                    } else {
                        if (lowerCase.contains("powervr")) {
                            if (!lowerCase.contains("ge8") && !lowerCase.contains("rogue ge")) {
                                return 0;
                            }
                            return -1;
                        }
                        return 0;
                    }
                }
                return 1;
            }
            return -1;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (android.graphics.Color.alpha(r15.getPixel(r1, r2)) >= 245) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap p(Bitmap bitmap) {
        Bitmap copy;
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width >= 8 && height >= 8) {
                if (Color.alpha(bitmap.getPixel(0, 0)) >= 245) {
                    int i6 = width - 1;
                    if (Color.alpha(bitmap.getPixel(i6, 0)) >= 245) {
                        int i7 = height - 1;
                        if (Color.alpha(bitmap.getPixel(0, i7)) >= 245) {
                        }
                    }
                }
                if (bitmap.isMutable()) {
                    copy = bitmap;
                } else {
                    copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                }
                if (copy != null) {
                    int[] iArr = new int[width * height];
                    copy.getPixels(iArr, 0, width, 0, 0, width, height);
                    int i8 = 0;
                    while (true) {
                        int i9 = -1;
                        if (i8 >= height) {
                            break;
                        }
                        int i10 = i8 * width;
                        int i11 = 0;
                        while (true) {
                            if (i11 < width) {
                                if ((iArr[i10 + i11] >>> 24) >= 245) {
                                    break;
                                }
                                i11++;
                            } else {
                                i11 = -1;
                                break;
                            }
                        }
                        if (i11 >= 0) {
                            int i12 = width - 1;
                            int i13 = i12;
                            while (true) {
                                if (i13 < i11) {
                                    break;
                                }
                                if ((iArr[i10 + i13] >>> 24) >= 245) {
                                    i9 = i13;
                                    break;
                                }
                                i13--;
                            }
                            if (i11 > 0) {
                                int i14 = iArr[i10 + i11] | (-16777216);
                                for (int i15 = 0; i15 < i11; i15++) {
                                    int i16 = i10 + i15;
                                    iArr[i16] = a(iArr[i16], i14);
                                }
                            }
                            if (i9 >= 0 && i9 < i12) {
                                int i17 = (-16777216) | iArr[i10 + i9];
                                while (true) {
                                    i9++;
                                    if (i9 < width) {
                                        int i18 = i10 + i9;
                                        iArr[i18] = a(iArr[i18], i17);
                                    }
                                }
                            }
                        }
                        i8++;
                    }
                    for (int i19 = 0; i19 < width; i19++) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < height) {
                                if ((iArr[(i20 * width) + i19] >>> 24) >= 245) {
                                    break;
                                }
                                i20++;
                            } else {
                                i20 = -1;
                                break;
                            }
                        }
                        if (i20 >= 0) {
                            int i21 = height - 1;
                            int i22 = i21;
                            while (true) {
                                if (i22 >= i20) {
                                    if ((iArr[(i22 * width) + i19] >>> 24) >= 245) {
                                        break;
                                    }
                                    i22--;
                                } else {
                                    i22 = -1;
                                    break;
                                }
                            }
                            if (i20 > 0) {
                                int i23 = iArr[(i20 * width) + i19] | (-16777216);
                                for (int i24 = 0; i24 < i20; i24++) {
                                    int i25 = (i24 * width) + i19;
                                    iArr[i25] = a(iArr[i25], i23);
                                }
                            }
                            if (i22 >= 0 && i22 < i21) {
                                int i26 = iArr[(i22 * width) + i19] | (-16777216);
                                while (true) {
                                    i22++;
                                    if (i22 < height) {
                                        int i27 = (i22 * width) + i19;
                                        iArr[i27] = a(iArr[i27], i26);
                                    }
                                }
                            }
                        }
                    }
                    copy.setPixels(iArr, 0, width, 0, 0, width, height);
                    return copy;
                }
            }
        }
        return bitmap;
    }

    public static int q(Bitmap bitmap) {
        char c6;
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int sqrt = (int) Math.sqrt((height * width) / 20);
        if (sqrt < 1) {
            sqrt = 1;
        }
        float[] fArr = new float[3];
        float[] fArr2 = new float[360];
        char c7 = 0;
        int i6 = -1;
        int i7 = 0;
        float f6 = -1.0f;
        while (true) {
            c6 = 2;
            if (i7 >= height) {
                break;
            }
            for (int i8 = 0; i8 < width; i8 += sqrt) {
                int pixel = bitmap.getPixel(i8, i7);
                if (((pixel >> 24) & 255) >= 128) {
                    Color.colorToHSV(pixel | (-16777216), fArr);
                    int i9 = (int) fArr[0];
                    if (i9 >= 0 && i9 < 360) {
                        float f7 = fArr2[i9] + (fArr[1] * fArr[2]);
                        fArr2[i9] = f7;
                        if (f7 > f6) {
                            i6 = i9;
                            f6 = f7;
                        }
                    }
                }
            }
            i7 += sqrt;
        }
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        int i11 = -16777216;
        float f8 = -1.0f;
        while (i10 < height) {
            int i12 = 0;
            while (i12 < width) {
                int pixel2 = bitmap.getPixel(i12, i10) | (-16777216);
                Color.colorToHSV(pixel2, fArr);
                if (((int) fArr[c7]) == i6) {
                    float f9 = fArr[1];
                    float f10 = fArr[c6];
                    int i13 = ((int) (f9 * 100.0f)) + ((int) (f10 * 10000.0f));
                    float f11 = f9 * f10;
                    Float f12 = (Float) sparseArray.get(i13);
                    if (f12 != null) {
                        f11 += f12.floatValue();
                    }
                    sparseArray.put(i13, Float.valueOf(f11));
                    if (f11 > f8) {
                        i11 = pixel2;
                        f8 = f11;
                    }
                }
                i12 += sqrt;
                c7 = 0;
                c6 = 2;
            }
            i10 += sqrt;
            c7 = 0;
            c6 = 2;
        }
        return i11;
    }

    public static Pair r(PackageManager packageManager, String str) {
        Iterator<ResolveInfo> it = packageManager.queryBroadcastReceivers(new Intent(str), 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (activityInfo.applicationInfo.flags & 1) != 0) {
                String str2 = activityInfo.packageName;
                try {
                    return Pair.create(str2, packageManager.getResourcesForApplication(str2));
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        return null;
    }

    public static byte[] s(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bitmap.getHeight() * bitmap.getWidth() * 4);
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap t(Context context, Bitmap bitmap) {
        int i6;
        Objects.toString(bitmap);
        Objects.toString(bitmap);
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                if (v(bitmap.getPixel(0, 0))) {
                    int i7 = width - 1;
                    if (v(bitmap.getPixel(i7, 0))) {
                        int i8 = height - 1;
                        if (v(bitmap.getPixel(i7, i8)) && v(bitmap.getPixel(0, i8))) {
                            i6 = 0;
                            if (i6 < 0) {
                                Objects.toString(bitmap);
                                int width2 = bitmap.getWidth();
                                int height2 = bitmap.getHeight();
                                int i9 = i6 * 2;
                                int i10 = width2 - i9;
                                int i11 = height2 - i9;
                                Bitmap createBitmap = Bitmap.createBitmap(bitmap, i6, i6, i10, i11);
                                if (com.luutinhit.launcher6.ioslauncher.j.f18400c < 0.44f) {
                                    createBitmap = p(createBitmap);
                                }
                                Bitmap createBitmap2 = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(createBitmap2);
                                Rect rect = new Rect(0, 0, i10, i11);
                                RectF rectF = new RectF(rect);
                                Paint paint = new Paint();
                                paint.setAntiAlias(true);
                                paint.setColor(-1);
                                paint.setStyle(Paint.Style.FILL);
                                canvas.drawARGB(0, 0, 0, 0);
                                com.luutinhit.launcher6.ioslauncher.j.b(canvas, rectF.width(), rectF.height(), paint);
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                canvas.drawBitmap(createBitmap, rect, rect, paint);
                                return Bitmap.createScaledBitmap(createBitmap2, width2, height2, true);
                            }
                            Objects.toString(bitmap);
                            int width3 = bitmap.getWidth();
                            int height3 = bitmap.getHeight();
                            Paint paint2 = new Paint();
                            paint2.setAntiAlias(true);
                            paint2.setColor(-1);
                            paint2.setStyle(Paint.Style.FILL);
                            Bitmap createBitmap3 = Bitmap.createBitmap(width3, height3, Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(createBitmap3);
                            float f6 = width3;
                            float f7 = height3;
                            com.luutinhit.launcher6.ioslauncher.j.b(canvas2, f6, f7, paint2);
                            canvas2.drawBitmap(Bitmap.createScaledBitmap(bitmap, (width3 * 4) / 5, (height3 * 4) / 5, true), f6 / 10.0f, f7 / 10.0f, new Paint(2));
                            return Bitmap.createScaledBitmap(createBitmap3, width3, height3, true);
                        }
                    }
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
                int min = Math.min(dimensionPixelSize, width / 9);
                int i12 = width - 1;
                int i13 = height - 1;
                i6 = 0;
                while (i6 <= min) {
                    int sqrt = (int) ((i6 / Math.sqrt(2.0d)) + (((Math.sqrt(2.0d) - 1.0d) / Math.sqrt(2.0d)) * dimensionPixelSize));
                    int i14 = i12 / 2;
                    int i15 = i12 - sqrt;
                    int i16 = i12 - i6;
                    int i17 = i13 / 2;
                    int i18 = i13 - sqrt;
                    int i19 = i13 - i6;
                    if (v(bitmap.getPixel(sqrt, sqrt)) && v(bitmap.getPixel(i14, i6)) && v(bitmap.getPixel(i15, sqrt)) && v(bitmap.getPixel(i16, i17)) && v(bitmap.getPixel(i15, i18)) && v(bitmap.getPixel(i14, i19)) && v(bitmap.getPixel(sqrt, i18)) && v(bitmap.getPixel(i6, i17))) {
                        break;
                    }
                    i6++;
                }
            }
        }
        i6 = -1;
        if (i6 < 0) {
        }
    }

    public static SharedPreferences u(Context context) {
        return context.getSharedPreferences("com.luutinhit.launcher6.prefs", 0);
    }

    public static boolean v(int i6) {
        Color.alpha(i6);
        if (((-16777216) & i6) != 0 && Color.alpha(i6) > 200) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(Context context) {
        char c6;
        boolean z5;
        int i6;
        ActivityManager activityManager;
        boolean z6;
        boolean z7;
        boolean z8;
        Boolean bool = f18263p;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        try {
            i6 = Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
        }
        if (i6 >= 26 && Runtime.getRuntime().availableProcessors() >= 4 && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && !activityManager.isLowRamDevice()) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
            if (memoryInfo.totalMem >= 2411724800L && deviceConfigurationInfo != null && deviceConfigurationInfo.reqGlEsVersion >= 196608 && !x()) {
                String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
                if (strArr != null && strArr.length > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (i6 >= 31 && c3.a() >= 31) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z6 && memoryInfo.totalMem >= 3221225472L && Runtime.getRuntime().availableProcessors() >= 4) {
                    if (deviceConfigurationInfo.reqGlEsVersion >= 196608) {
                        z8 = true;
                        if (z7 && !z8) {
                            c6 = 1;
                        } else {
                            c6 = 2;
                        }
                        if (c6 <= 0) {
                            f18263p = Boolean.FALSE;
                            return false;
                        }
                        if (c6 == 2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        try {
                            SharedPreferences sharedPreferences = context.getSharedPreferences("liquid_glass_hw_probe", 0);
                            String string = sharedPreferences.getString("probe_fingerprint", null);
                            boolean z9 = sharedPreferences.getBoolean("probe_completed", false);
                            int i7 = sharedPreferences.getInt("probe_version", 0);
                            if (z9 && i7 == 3 && Build.FINGERPRINT.equals(string)) {
                                boolean z10 = sharedPreferences.getBoolean("probe_supported", false);
                                f18263p = Boolean.valueOf(z10);
                                return z10;
                            }
                        } catch (Throwable unused2) {
                        }
                        AtomicBoolean atomicBoolean = f18265r;
                        if (atomicBoolean.compareAndSet(false, true)) {
                            try {
                                new Handler(Looper.getMainLooper()).postDelayed(new d3(context, 2), 2500L);
                            } catch (Throwable unused3) {
                                atomicBoolean.set(false);
                            }
                        }
                        f18263p = Boolean.valueOf(z5);
                        return z5;
                    }
                }
                z8 = false;
                if (z7) {
                }
                c6 = 2;
                if (c6 <= 0) {
                }
            }
        }
        c6 = 0;
        if (c6 <= 0) {
        }
    }

    public static boolean x() {
        String str;
        String str2;
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MODEL;
            if (!TextUtils.isEmpty(str)) {
                str2 = Build.SOC_MODEL;
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("SM6115") || upperCase.contains("SM6225") || upperCase.contains("SM4250") || upperCase.contains("SM4350") || upperCase.contains("MT6768") || upperCase.contains("MT6789") || upperCase.contains("MT6785") || upperCase.contains("MT6769")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean y(Intent intent) {
        if (intent != null && "android.intent.action.MAIN".equals(intent.getAction()) && intent.getComponent() != null && intent.getCategories() != null && intent.getCategories().size() == 1 && intent.hasCategory("android.intent.category.LAUNCHER") && TextUtils.isEmpty(intent.getDataString())) {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return true;
            }
            Set<String> keySet = extras.keySet();
            if (keySet.size() == 1 && keySet.contains("profile")) {
                return true;
            }
        }
        return false;
    }

    public static boolean z(Resources resources) {
        if (f18260m && resources.getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }
}
