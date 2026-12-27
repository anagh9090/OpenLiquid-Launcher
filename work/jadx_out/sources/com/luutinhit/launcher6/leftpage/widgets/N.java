package com.luutinhit.launcher6.leftpage.widgets;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.notification.NotificationListener;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: p, reason: collision with root package name */
    public static volatile N f18723p;

    /* renamed from: a, reason: collision with root package name */
    public final Context f18724a;

    /* renamed from: d, reason: collision with root package name */
    public final ComponentName f18727d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final MediaSessionManager f18728f;
    public MediaController g;

    /* renamed from: j, reason: collision with root package name */
    public String f18731j;

    /* renamed from: k, reason: collision with root package name */
    public Bitmap f18732k;

    /* renamed from: l, reason: collision with root package name */
    public int f18733l;

    /* renamed from: m, reason: collision with root package name */
    public M f18734m;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f18725b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f18726c = new CopyOnWriteArrayList();

    /* renamed from: h, reason: collision with root package name */
    public boolean f18729h = false;

    /* renamed from: i, reason: collision with root package name */
    public long f18730i = 0;

    /* renamed from: n, reason: collision with root package name */
    public final H f18735n = new MediaSessionManager.OnActiveSessionsChangedListener() { // from class: com.luutinhit.launcher6.leftpage.widgets.H
        @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
        public final void onActiveSessionsChanged(List list) {
            N.this.o(list);
        }
    };

    /* renamed from: o, reason: collision with root package name */
    public final K f18736o = new K(this);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.luutinhit.launcher6.leftpage.widgets.H] */
    public N(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f18724a = applicationContext;
        this.f18727d = new ComponentName(applicationContext, (Class<?>) NotificationListener.class);
        int l2 = android.support.v4.media.session.i.l(applicationContext, R.color.widget_music_accent_default);
        this.e = l2;
        this.f18733l = l2;
        try {
            this.f18728f = (MediaSessionManager) applicationContext.getSystemService("media_session");
        } catch (Throwable th) {
            th.getMessage();
        }
        this.f18734m = new M(i(), false, null, null, null, false, 0L, 0L, 0L, 1.0f, this.e, null);
    }

    public static Bitmap e(Bitmap bitmap) {
        Bitmap.Config config;
        Bitmap copy;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            float min = Math.min(1.0f, 160.0f / Math.max(width, height));
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Up.d(1, width, min), Up.d(1, height, min), true);
            if (!bitmap.hasAlpha()) {
                Bitmap.Config config2 = createScaledBitmap.getConfig();
                Bitmap.Config config3 = Bitmap.Config.RGB_565;
                if (config2 != config3 && (copy = createScaledBitmap.copy(config3, false)) != null) {
                    if (createScaledBitmap != bitmap) {
                        createScaledBitmap.recycle();
                    }
                    return copy;
                }
            }
            if (createScaledBitmap == bitmap) {
                if (bitmap.hasAlpha()) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                return bitmap.copy(config, false);
            }
            return createScaledBitmap;
        }
        return null;
    }

    public static N g(Context context) {
        if (f18723p == null) {
            synchronized (N.class) {
                try {
                    if (f18723p == null) {
                        f18723p = new N(context);
                    }
                } finally {
                }
            }
        }
        return f18723p;
    }

    public static void p(int i6) {
        N n2 = f18723p;
        if (n2 != null) {
            if ((i6 >= 20 && !n2.h()) || i6 == 15 || i6 >= 60) {
                n2.b();
            }
        }
    }

    public final void a(long j6, String str, Bitmap bitmap, int i6) {
        if (j6 == this.f18730i && Objects.equals(str, this.f18731j)) {
            Bitmap bitmap2 = this.f18732k;
            this.f18732k = bitmap;
            this.f18733l = i6;
            M m5 = this.f18734m;
            this.f18734m = new M(m5.f18660a, m5.f18661b, m5.f18662c, m5.f18663d, m5.e, m5.f18664f, m5.g, m5.f18665h, m5.f18666i, m5.f18667j, i6, bitmap);
            j();
            if (bitmap2 != null && bitmap2 != bitmap && !bitmap2.isRecycled()) {
                bitmap2.recycle();
                return;
            }
            return;
        }
        if (bitmap != null && !bitmap.isRecycled() && bitmap != this.f18732k) {
            bitmap.recycle();
        }
    }

    public final void b() {
        this.f18731j = null;
        this.f18733l = this.e;
        Bitmap bitmap = this.f18732k;
        this.f18732k = null;
        boolean i6 = i();
        M m5 = this.f18734m;
        this.f18734m = new M(i6, m5.f18661b, m5.f18662c, m5.f18663d, m5.e, m5.f18664f, m5.g, m5.f18665h, m5.f18666i, m5.f18667j, this.e, null);
        j();
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (r7 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap c(String str) {
        int i6;
        Context context = this.f18724a;
        try {
            Uri parse = Uri.parse(str);
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i7 = 1;
            options.inJustDecodeBounds = true;
            InputStream openInputStream = context.getContentResolver().openInputStream(parse);
            if (openInputStream == null) {
                if (openInputStream != null) {
                    openInputStream.close();
                }
                return null;
            }
            try {
                BitmapFactory.decodeStream(openInputStream, null, options);
                openInputStream.close();
                int i8 = options.outWidth;
                if (i8 > 0 && (i6 = options.outHeight) > 0) {
                    while (Math.max(i8, i6) / i7 > 320) {
                        i7 *= 2;
                    }
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = i7;
                    options2.inPreferredConfig = Bitmap.Config.RGB_565;
                    openInputStream = context.getContentResolver().openInputStream(parse);
                    if (openInputStream != null) {
                        try {
                            Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options2);
                            if (decodeStream != null) {
                                if (Math.max(decodeStream.getWidth(), decodeStream.getHeight()) > 160) {
                                    Bitmap e = e(decodeStream);
                                    if (e != decodeStream) {
                                        decodeStream.recycle();
                                    }
                                    openInputStream.close();
                                    return e;
                                }
                                openInputStream.close();
                                return decodeStream;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    openInputStream.close();
                    return null;
                }
                return null;
            } finally {
                try {
                    openInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void d(int i6) {
        try {
            AudioManager audioManager = (AudioManager) this.f18724a.getSystemService("audio");
            if (audioManager != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, i6, 0));
                audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 1, i6, 0));
            }
        } catch (Throwable unused) {
        }
    }

    public final void f() {
        MediaSessionManager mediaSessionManager = this.f18728f;
        if (mediaSessionManager != null && !this.f18729h && i()) {
            try {
                mediaSessionManager.addOnActiveSessionsChangedListener(this.f18735n, this.f18727d, this.f18725b);
                this.f18729h = true;
            } catch (SecurityException unused) {
                this.f18729h = false;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public final boolean h() {
        Iterator it = this.f18726c.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        NotificationListener notificationListener;
        if (NotificationListener.f20330p) {
            notificationListener = NotificationListener.f20328n;
        } else {
            notificationListener = null;
        }
        if (notificationListener != null) {
            return true;
        }
        try {
            String string = Settings.Secure.getString(this.f18724a.getContentResolver(), "enabled_notification_listeners");
            if (!TextUtils.isEmpty(string)) {
                if (string.contains(this.f18727d.flattenToString())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void j() {
        M m5 = this.f18734m;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f18726c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            L l2 = (L) weakReference.get();
            if (l2 != null) {
                ((MusicWidget) l2).K0(m5);
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public final void k(Context context) {
        if (context == null) {
            context = this.f18724a;
        }
        MediaController mediaController = this.g;
        if (mediaController != null) {
            try {
                PendingIntent sessionActivity = mediaController.getSessionActivity();
                if (sessionActivity != null) {
                    sessionActivity.send();
                    return;
                }
            } catch (Throwable unused) {
            }
            String packageName = this.g.getPackageName();
            if (!TextUtils.isEmpty(packageName)) {
                try {
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName);
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        return;
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        try {
            Intent makeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_MUSIC");
            makeMainSelectorActivity.addFlags(268435456);
            context.startActivity(makeMainSelectorActivity);
        } catch (Throwable unused3) {
        }
    }

    public final void l(MusicWidget musicWidget, boolean z5) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f18726c;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            L l2 = (L) weakReference.get();
            if (l2 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else if (l2 == musicWidget) {
                if (z5) {
                    z6 = true;
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
        }
        if (z5 && !z6) {
            copyOnWriteArrayList.add(new WeakReference(musicWidget));
        }
    }

    public final void m() {
        MediaSessionManager mediaSessionManager;
        boolean i6 = i();
        if (i6 && (mediaSessionManager = this.f18728f) != null) {
            f();
            try {
                o(mediaSessionManager.getActiveSessions(this.f18727d));
                return;
            } catch (SecurityException unused) {
                q(false);
                return;
            } catch (Throwable th) {
                th.getMessage();
                q(i6);
                return;
            }
        }
        q(i6);
    }

    public final void n(boolean z5) {
        String str;
        String str2;
        long j6;
        boolean z6;
        long j7;
        float f6;
        String str3;
        String str4;
        Bitmap bitmap;
        Bitmap bitmap2;
        String str5;
        String str6;
        N n2 = this;
        MediaController mediaController = n2.g;
        if (mediaController == null) {
            n2.q(n2.i());
            return;
        }
        PlaybackState playbackState = mediaController.getPlaybackState();
        MediaMetadata metadata = mediaController.getMetadata();
        final String str7 = null;
        long j8 = 0;
        if (metadata != null) {
            CharSequence text = metadata.getText("android.media.metadata.DISPLAY_TITLE");
            if (TextUtils.isEmpty(text)) {
                text = metadata.getText("android.media.metadata.TITLE");
            }
            if (!TextUtils.isEmpty(text)) {
                str5 = text.toString();
            } else {
                str5 = null;
            }
            CharSequence text2 = metadata.getText("android.media.metadata.ARTIST");
            if (TextUtils.isEmpty(text2)) {
                text2 = metadata.getText("android.media.metadata.DISPLAY_SUBTITLE");
            }
            if (!TextUtils.isEmpty(text2)) {
                str6 = text2.toString();
            } else {
                str6 = null;
            }
            str = str5;
            str2 = str6;
            j6 = Math.max(0L, metadata.getLong("android.media.metadata.DURATION"));
        } else {
            str = null;
            str2 = null;
            j6 = 0;
        }
        if (playbackState != null && playbackState.getState() == 3) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (playbackState != null) {
            j7 = Math.max(0L, playbackState.getPosition());
        } else {
            j7 = 0;
        }
        if (playbackState != null) {
            j8 = playbackState.getLastPositionUpdateTime();
        }
        long j9 = j8;
        if (playbackState != null) {
            f6 = playbackState.getPlaybackSpeed();
        } else {
            f6 = 1.0f;
        }
        String packageName = mediaController.getPackageName();
        StringBuilder sb = new StringBuilder();
        String str8 = "";
        if (packageName == null) {
            str3 = "";
        } else {
            str3 = packageName;
        }
        sb.append(str3);
        sb.append("|");
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        sb.append(str4);
        sb.append("|");
        if (str2 != null) {
            str8 = str2;
        }
        sb.append(str8);
        final String sb2 = sb.toString();
        if (z5 || !Objects.equals(sb2, n2.f18731j)) {
            n2.f18731j = sb2;
            final long j10 = n2.f18730i + 1;
            n2.f18730i = j10;
            if (metadata == null) {
                n2.a(j10, sb2, null, n2.e);
                n2 = this;
            } else {
                int i6 = 0;
                if (metadata.getBitmap("android.media.metadata.ALBUM_ART") != null) {
                    bitmap = metadata.getBitmap("android.media.metadata.ALBUM_ART");
                } else {
                    bitmap = metadata.getBitmap("android.media.metadata.ART");
                }
                if (bitmap != null) {
                    bitmap2 = null;
                } else {
                    bitmap2 = metadata.getBitmap("android.media.metadata.DISPLAY_ICON");
                }
                if (bitmap == null && bitmap2 == null) {
                    String[] strArr = {metadata.getString("android.media.metadata.ALBUM_ART_URI"), metadata.getString("android.media.metadata.ART_URI"), metadata.getString("android.media.metadata.DISPLAY_ICON_URI")};
                    while (true) {
                        if (i6 >= 3) {
                            break;
                        }
                        String str9 = strArr[i6];
                        if (!TextUtils.isEmpty(str9)) {
                            str7 = str9;
                            break;
                        }
                        i6++;
                    }
                }
                final Bitmap bitmap3 = bitmap2;
                final Bitmap bitmap4 = bitmap;
                n2 = this;
                f3.f18262o.execute(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.I
                    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x006a A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:32:0x0013, B:34:0x0019, B:10:0x002c, B:12:0x0032, B:15:0x005a, B:17:0x006a, B:24:0x0054, B:26:0x0058, B:6:0x0020, B:8:0x0026), top: B:31:0x0013 }] */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int a6;
                        float[] fArr;
                        String str10 = str7;
                        final N n5 = N.this;
                        n5.getClass();
                        Bitmap bitmap5 = bitmap4;
                        if (bitmap5 == null) {
                            bitmap5 = bitmap3;
                        }
                        Bitmap bitmap6 = null;
                        int i7 = n5.e;
                        if (bitmap5 != null) {
                            try {
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                            if (!bitmap5.isRecycled()) {
                                bitmap6 = N.e(bitmap5);
                                if (bitmap6 != null && !bitmap6.isRecycled()) {
                                    androidx.emoji2.text.m mVar = new androidx.emoji2.text.m(bitmap6);
                                    mVar.f5976a = 8;
                                    h0.e b2 = mVar.b();
                                    a6 = b2.a(h0.f.e, 0);
                                    int a7 = b2.a(h0.f.f21614h, 0);
                                    if (a6 == 0) {
                                        i7 = a6;
                                    } else if (a7 != 0) {
                                        i7 = a7;
                                    } else {
                                        h0.d dVar = b2.f21611d;
                                        if (dVar != null) {
                                            i7 = dVar.f21604d;
                                        }
                                    }
                                    fArr = new float[3];
                                    Color.colorToHSV(i7, fArr);
                                    if (fArr[2] < 0.45f) {
                                        fArr[2] = 0.65f;
                                        i7 = Color.HSVToColor(fArr);
                                    }
                                }
                                final Bitmap bitmap7 = bitmap6;
                                final int i8 = i7;
                                Handler handler = n5.f18725b;
                                final long j11 = j10;
                                final String str11 = sb2;
                                handler.post(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.J
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        N.this.a(j11, str11, bitmap7, i8);
                                    }
                                });
                            }
                        }
                        if (!TextUtils.isEmpty(str10)) {
                            bitmap6 = n5.c(str10);
                        }
                        if (bitmap6 != null) {
                            androidx.emoji2.text.m mVar2 = new androidx.emoji2.text.m(bitmap6);
                            mVar2.f5976a = 8;
                            h0.e b22 = mVar2.b();
                            a6 = b22.a(h0.f.e, 0);
                            int a72 = b22.a(h0.f.f21614h, 0);
                            if (a6 == 0) {
                            }
                            fArr = new float[3];
                            Color.colorToHSV(i7, fArr);
                            if (fArr[2] < 0.45f) {
                            }
                        }
                        final Bitmap bitmap72 = bitmap6;
                        final int i82 = i7;
                        Handler handler2 = n5.f18725b;
                        final long j112 = j10;
                        final String str112 = sb2;
                        handler2.post(new Runnable() { // from class: com.luutinhit.launcher6.leftpage.widgets.J
                            @Override // java.lang.Runnable
                            public final void run() {
                                N.this.a(j112, str112, bitmap72, i82);
                            }
                        });
                    }
                });
            }
        }
        n2.f18734m = new M(true, true, packageName, str, str2, z6, j7, j6, j9, f6, n2.f18733l, n2.f18732k);
        n2.j();
    }

    public final void o(List list) {
        int state;
        if (!i()) {
            q(false);
            return;
        }
        MediaController mediaController = null;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaController mediaController2 = (MediaController) it.next();
                if (mediaController2 != null) {
                    if (mediaController == null) {
                        mediaController = mediaController2;
                    }
                    PlaybackState playbackState = mediaController2.getPlaybackState();
                    if (playbackState != null && ((state = playbackState.getState()) == 3 || state == 6 || state == 4 || state == 5)) {
                        mediaController = mediaController2;
                        break;
                    }
                }
            }
        }
        if (mediaController == null) {
            q(true);
            return;
        }
        MediaController mediaController3 = this.g;
        if (mediaController3 != null && Objects.equals(mediaController3.getSessionToken(), mediaController.getSessionToken())) {
            n(false);
            return;
        }
        MediaController mediaController4 = this.g;
        K k5 = this.f18736o;
        if (mediaController4 != null) {
            try {
                mediaController4.unregisterCallback(k5);
            } catch (Throwable unused) {
            }
        }
        this.g = mediaController;
        try {
            mediaController.registerCallback(k5, this.f18725b);
        } catch (Throwable unused2) {
        }
        n(true);
    }

    public final void q(boolean z5) {
        MediaController mediaController = this.g;
        if (mediaController != null) {
            try {
                mediaController.unregisterCallback(this.f18736o);
            } catch (Throwable unused) {
            }
            this.g = null;
        }
        this.f18730i++;
        this.f18731j = null;
        int i6 = this.e;
        this.f18733l = i6;
        Bitmap bitmap = this.f18732k;
        this.f18732k = null;
        this.f18734m = new M(z5, false, null, null, null, false, 0L, 0L, 0L, 1.0f, i6, null);
        j();
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }
}
