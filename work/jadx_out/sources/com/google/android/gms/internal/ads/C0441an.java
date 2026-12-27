package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import android.view.WindowManager;
import java.io.IOException;
import org.json.JSONException;

/* renamed from: com.google.android.gms.internal.ads.an, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0441an implements Lt, InterfaceC1531zi {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11354k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f11355l;

    public /* synthetic */ C0441an(Context context, int i6) {
        this.f11354k = i6;
        this.f11355l = context;
    }

    public LE a(KE ke) {
        String str;
        MediaCodec mediaCodec;
        A0 a02;
        ME c0513cF;
        FE fe;
        Context context;
        int i6 = AbstractC1230sp.f14158a;
        int i7 = 0;
        MediaCodec mediaCodec2 = null;
        r4 = null;
        FE fe2 = null;
        mediaCodec2 = null;
        if (i6 >= 23 && (i6 >= 31 || ((context = this.f11355l) != null && i6 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            int b2 = AbstractC0734ha.b(ke.f9059c.f7130m);
            switch (b2) {
                case -2:
                    str = "none";
                    break;
                case -1:
                    str = "unknown";
                    break;
                case 0:
                    str = "default";
                    break;
                case 1:
                    str = "audio";
                    break;
                case 2:
                    str = "video";
                    break;
                case 3:
                    str = "text";
                    break;
                case 4:
                    str = "image";
                    break;
                case 5:
                    str = "metadata";
                    break;
                default:
                    str = "camera motion";
                    break;
            }
            AbstractC0821jb.v("Creating an asynchronous MediaCodec adapter for track type ".concat(str));
            String str2 = ke.f9057a.f9577a;
            try {
                Trace.beginSection("createCodec:" + str2);
                mediaCodec = MediaCodec.createByCodecName(str2);
                try {
                    a02 = ke.f9059c;
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e4) {
                e = e4;
                mediaCodec = null;
            }
            try {
                if (i6 >= 34) {
                    if (i6 < 35) {
                        if (AbstractC0734ha.g(a02.f7130m)) {
                        }
                    }
                    c0513cF = new C0513cF(mediaCodec);
                    i7 = 4;
                    fe = new FE(mediaCodec, new HandlerThread(FE.k(b2, "ExoPlayer:MediaCodecAsyncAdapter:")), c0513cF);
                    Trace.endSection();
                    FE.e(fe, ke.f9058b, ke.f9060d, i7);
                    return fe;
                }
                Trace.endSection();
                FE.e(fe, ke.f9058b, ke.f9060d, i7);
                return fe;
            } catch (Exception e6) {
                e = e6;
                fe2 = fe;
                if (fe2 == null) {
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                } else {
                    fe2.l();
                }
                throw e;
            }
            c0513cF = new HE(mediaCodec, new HandlerThread(FE.k(b2, "ExoPlayer:MediaCodecQueueingThread:")));
            fe = new FE(mediaCodec, new HandlerThread(FE.k(b2, "ExoPlayer:MediaCodecAsyncAdapter:")), c0513cF);
        } else {
            try {
                String str3 = ke.f9057a.f9577a;
                Trace.beginSection("createCodec:".concat(str3));
                MediaCodec createByCodecName = MediaCodec.createByCodecName(str3);
                Trace.endSection();
                try {
                    Trace.beginSection("configureCodec");
                    createByCodecName.configure(ke.f9058b, ke.f9060d, (MediaCrypto) null, 0);
                    Trace.endSection();
                    Trace.beginSection("startCodec");
                    createByCodecName.start();
                    Trace.endSection();
                    return new C1103pt(createByCodecName);
                } catch (IOException | RuntimeException e7) {
                    e = e7;
                    mediaCodec2 = createByCodecName;
                    if (mediaCodec2 != null) {
                        mediaCodec2.release();
                    }
                    throw e;
                }
            } catch (IOException e8) {
                e = e8;
            } catch (RuntimeException e9) {
                e = e9;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0157, code lost:
    
        if (new org.json.JSONObject(r7.getString("app_settings_json", "{}")).optBoolean("local_flags_enabled") != false) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086 A[Catch: all -> 0x006f, Merged into TryCatch #2 {all -> 0x0028, all -> 0x006f, blocks: (B:11:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x002f, B:18:0x0031, B:20:0x0043, B:21:0x0047, B:23:0x0049, B:45:0x00c1, B:46:0x00c8, B:54:0x00fa, B:60:0x0165, B:70:0x019b, B:71:0x01a2, B:97:0x01a4, B:98:0x01ab, B:26:0x005d, B:29:0x0067, B:33:0x0075, B:35:0x0079, B:37:0x0086, B:38:0x0090, B:40:0x0096, B:42:0x00a6, B:44:0x00bd, B:47:0x00cb, B:49:0x00cf, B:51:0x00df, B:53:0x00f6, B:55:0x0102, B:58:0x0159, B:61:0x016e, B:63:0x0172, B:64:0x017d, B:66:0x018d, B:68:0x0191, B:69:0x0194, B:73:0x0179, B:74:0x0113, B:76:0x0121, B:78:0x0129, B:81:0x0149, B:83:0x014c, B:89:0x015f, B:90:0x0162, B:92:0x0080, B:80:0x012d), top: B:10:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096 A[Catch: all -> 0x006f, Merged into TryCatch #2 {all -> 0x0028, all -> 0x006f, blocks: (B:11:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x002f, B:18:0x0031, B:20:0x0043, B:21:0x0047, B:23:0x0049, B:45:0x00c1, B:46:0x00c8, B:54:0x00fa, B:60:0x0165, B:70:0x019b, B:71:0x01a2, B:97:0x01a4, B:98:0x01ab, B:26:0x005d, B:29:0x0067, B:33:0x0075, B:35:0x0079, B:37:0x0086, B:38:0x0090, B:40:0x0096, B:42:0x00a6, B:44:0x00bd, B:47:0x00cb, B:49:0x00cf, B:51:0x00df, B:53:0x00f6, B:55:0x0102, B:58:0x0159, B:61:0x016e, B:63:0x0172, B:64:0x017d, B:66:0x018d, B:68:0x0191, B:69:0x0194, B:73:0x0179, B:74:0x0113, B:76:0x0121, B:78:0x0129, B:81:0x0149, B:83:0x014c, B:89:0x015f, B:90:0x0162, B:92:0x0080, B:80:0x012d), top: B:10:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf A[Catch: all -> 0x006f, Merged into TryCatch #2 {all -> 0x0028, all -> 0x006f, blocks: (B:11:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x002f, B:18:0x0031, B:20:0x0043, B:21:0x0047, B:23:0x0049, B:45:0x00c1, B:46:0x00c8, B:54:0x00fa, B:60:0x0165, B:70:0x019b, B:71:0x01a2, B:97:0x01a4, B:98:0x01ab, B:26:0x005d, B:29:0x0067, B:33:0x0075, B:35:0x0079, B:37:0x0086, B:38:0x0090, B:40:0x0096, B:42:0x00a6, B:44:0x00bd, B:47:0x00cb, B:49:0x00cf, B:51:0x00df, B:53:0x00f6, B:55:0x0102, B:58:0x0159, B:61:0x016e, B:63:0x0172, B:64:0x017d, B:66:0x018d, B:68:0x0191, B:69:0x0194, B:73:0x0179, B:74:0x0113, B:76:0x0121, B:78:0x0129, B:81:0x0149, B:83:0x014c, B:89:0x015f, B:90:0x0162, B:92:0x0080, B:80:0x012d), top: B:10:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165 A[Catch: all -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0028, all -> 0x006f, blocks: (B:11:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x002f, B:18:0x0031, B:20:0x0043, B:21:0x0047, B:23:0x0049, B:45:0x00c1, B:46:0x00c8, B:54:0x00fa, B:60:0x0165, B:70:0x019b, B:71:0x01a2, B:97:0x01a4, B:98:0x01ab, B:26:0x005d, B:29:0x0067, B:33:0x0075, B:35:0x0079, B:37:0x0086, B:38:0x0090, B:40:0x0096, B:42:0x00a6, B:44:0x00bd, B:47:0x00cb, B:49:0x00cf, B:51:0x00df, B:53:0x00f6, B:55:0x0102, B:58:0x0159, B:61:0x016e, B:63:0x0172, B:64:0x017d, B:66:0x018d, B:68:0x0191, B:69:0x0194, B:73:0x0179, B:74:0x0113, B:76:0x0121, B:78:0x0129, B:81:0x0149, B:83:0x014c, B:89:0x015f, B:90:0x0162, B:92:0x0080, B:80:0x012d), top: B:10:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016e A[Catch: all -> 0x006f, Merged into TryCatch #2 {all -> 0x0028, all -> 0x006f, blocks: (B:11:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x002f, B:18:0x0031, B:20:0x0043, B:21:0x0047, B:23:0x0049, B:45:0x00c1, B:46:0x00c8, B:54:0x00fa, B:60:0x0165, B:70:0x019b, B:71:0x01a2, B:97:0x01a4, B:98:0x01ab, B:26:0x005d, B:29:0x0067, B:33:0x0075, B:35:0x0079, B:37:0x0086, B:38:0x0090, B:40:0x0096, B:42:0x00a6, B:44:0x00bd, B:47:0x00cb, B:49:0x00cf, B:51:0x00df, B:53:0x00f6, B:55:0x0102, B:58:0x0159, B:61:0x016e, B:63:0x0172, B:64:0x017d, B:66:0x018d, B:68:0x0191, B:69:0x0194, B:73:0x0179, B:74:0x0113, B:76:0x0121, B:78:0x0129, B:81:0x0149, B:83:0x014c, B:89:0x015f, B:90:0x0162, B:92:0x0080, B:80:0x012d), top: B:10:0x0021 }, TRY_ENTER, TRY_LEAVE] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0113 A[Catch: all -> 0x006f, Merged into TryCatch #2 {all -> 0x0028, all -> 0x006f, blocks: (B:11:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x002f, B:18:0x0031, B:20:0x0043, B:21:0x0047, B:23:0x0049, B:45:0x00c1, B:46:0x00c8, B:54:0x00fa, B:60:0x0165, B:70:0x019b, B:71:0x01a2, B:97:0x01a4, B:98:0x01ab, B:26:0x005d, B:29:0x0067, B:33:0x0075, B:35:0x0079, B:37:0x0086, B:38:0x0090, B:40:0x0096, B:42:0x00a6, B:44:0x00bd, B:47:0x00cb, B:49:0x00cf, B:51:0x00df, B:53:0x00f6, B:55:0x0102, B:58:0x0159, B:61:0x016e, B:63:0x0172, B:64:0x017d, B:66:0x018d, B:68:0x0191, B:69:0x0194, B:73:0x0179, B:74:0x0113, B:76:0x0121, B:78:0x0129, B:81:0x0149, B:83:0x014c, B:89:0x015f, B:90:0x0162, B:92:0x0080, B:80:0x012d), top: B:10:0x0021 }] */
    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo5b() {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        boolean z5 = false;
        switch (this.f11354k) {
            case 0:
                C0585e0 c0585e0 = AbstractC0821jb.f12649O;
                if (c0585e0.f11932l) {
                    return Boolean.TRUE;
                }
                Context applicationContext = this.f11355l.getApplicationContext();
                if (applicationContext != null) {
                    if (!c0585e0.f11932l) {
                        c0585e0.f11932l = true;
                        C0576ds a6 = C0576ds.a();
                        a6.getClass();
                        a6.f11911b = new Ur(new Handler(), applicationContext, a6);
                        Wr wr = Wr.f10870n;
                        boolean z6 = applicationContext instanceof Application;
                        if (z6) {
                            ((Application) applicationContext).registerActivityLifecycleCallbacks(wr);
                        }
                        L.f9129b = (UiModeManager) applicationContext.getSystemService("uimode");
                        WindowManager windowManager = AbstractC0838js.f12713a;
                        AbstractC0838js.f12715c = applicationContext.getResources().getDisplayMetrics().density;
                        AbstractC0838js.f12713a = (WindowManager) applicationContext.getSystemService("window");
                        applicationContext.registerReceiver(new BroadcastReceiver(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
                        C0533cs.f11665m.f11667l = applicationContext.getApplicationContext();
                        Vr vr = Vr.e;
                        if (!vr.f10738a) {
                            Zr zr = (Zr) vr.f10741d;
                            if (z6) {
                                ((Application) applicationContext).registerActivityLifecycleCallbacks(zr);
                            }
                            zr.f11258m = vr;
                            zr.f11256k = true;
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (runningAppProcessInfo.importance == 100) {
                                z5 = true;
                            }
                            zr.f11257l = z5;
                            vr.f10739b = zr.f11257l;
                            vr.f10738a = true;
                        }
                    }
                    return Boolean.valueOf(c0585e0.f11932l);
                }
                throw new IllegalArgumentException("Application Context cannot be null");
            case 1:
                C1161r7 c1161r7 = AbstractC1293u7.f14557a;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = B1.r.f441d.f444c;
                Context context = this.f11355l;
                if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14209m) {
                    synchronized (sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14207k) {
                        try {
                            if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14209m) {
                                if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n) {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n = true;
                                }
                                sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14215s = TextUtils.equals(context.getPackageName(), "com.google.android.gms");
                                if (context.getApplicationContext() != null) {
                                    context = context.getApplicationContext();
                                }
                                sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q = context;
                                try {
                                    sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14212p = c2.b.a(context).b(128, sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q.getPackageName()).metaData;
                                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                                }
                                Context context2 = sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q;
                                Context a7 = T1.i.a(context2);
                                if (a7 != null || context2 == null || (a7 = context2.getApplicationContext()) != null) {
                                    context2 = a7;
                                }
                                if (context2 != null) {
                                    C1110q c1110q = B1.r.f441d.f443b;
                                    try {
                                        sharedPreferences = context2.getSharedPreferences("google_ads_flags", 0);
                                    } catch (IllegalStateException unused2) {
                                        E1.k.j(5);
                                    }
                                    if (sharedPreferences != null) {
                                        AbstractC0855k8.f12756a.set(new C1205s7(sharedPreferences));
                                    }
                                    if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14215s) {
                                        O3 o32 = N7.f9442d;
                                        if (((Long) o32.t()).longValue() > 0 && K.T(sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q, "crash_without_write") >= ((Long) o32.t()).longValue()) {
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14216t = true;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14209m = true;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n = false;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14208l.open();
                                        }
                                    }
                                    if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14215s) {
                                        O3 o33 = N7.f9443f;
                                        if (((Long) o33.t()).longValue() > 0 && K.T(sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q, "init_without_write") >= ((Long) o33.t()).longValue()) {
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14216t = true;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14209m = true;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n = false;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14208l.open();
                                        }
                                    }
                                    Context context3 = sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q;
                                    if (!((Boolean) V7.f10520h.t()).booleanValue()) {
                                        if (((Boolean) V7.f10521i.t()).booleanValue() && (r7 = context3.getSharedPreferences("admob", 0)) != null) {
                                            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                                            try {
                                                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                try {
                                                    break;
                                                } catch (JSONException unused3) {
                                                }
                                            } finally {
                                                StrictMode.setThreadPolicy(threadPolicy);
                                            }
                                        }
                                        if (context2 == null) {
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n = false;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14208l.open();
                                        } else {
                                            C1110q c1110q2 = B1.r.f441d.f443b;
                                            try {
                                                sharedPreferences2 = context2.getSharedPreferences("google_ads_flags", 0);
                                            } catch (IllegalStateException unused4) {
                                                E1.k.j(5);
                                                sharedPreferences2 = null;
                                            }
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14211o = sharedPreferences2;
                                            if (!((Boolean) V7.f10515a.t()).booleanValue() && (sharedPreferences3 = sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14211o) != null) {
                                                sharedPreferences3.registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC1249t7);
                                            }
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.c(sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14211o);
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14209m = true;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n = false;
                                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14208l.open();
                                        }
                                    }
                                    context2 = sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q;
                                    if (context2 == null) {
                                    }
                                }
                                sharedPreferences = null;
                                if (sharedPreferences != null) {
                                }
                                if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14215s) {
                                }
                                if (!sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14215s) {
                                }
                                Context context32 = sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q;
                                if (!((Boolean) V7.f10520h.t()).booleanValue()) {
                                }
                                context2 = sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14213q;
                                if (context2 == null) {
                                }
                            }
                        } catch (Throwable th) {
                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14210n = false;
                            sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.f14208l.open();
                            throw th;
                        } finally {
                        }
                    }
                }
                return null;
            default:
                return new C0863kG(this.f11355l);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ((Ph) obj).U(this.f11355l);
    }
}
