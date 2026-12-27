package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Ld, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC0323Ld extends AbstractC0329Md implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: C, reason: collision with root package name */
    public static final HashMap f9168C;

    /* renamed from: A, reason: collision with root package name */
    public boolean f9169A;

    /* renamed from: B, reason: collision with root package name */
    public Integer f9170B;

    /* renamed from: m, reason: collision with root package name */
    public final C0354Qe f9171m;

    /* renamed from: n, reason: collision with root package name */
    public final C0389Wd f9172n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f9173o;

    /* renamed from: p, reason: collision with root package name */
    public int f9174p;

    /* renamed from: q, reason: collision with root package name */
    public int f9175q;

    /* renamed from: r, reason: collision with root package name */
    public MediaPlayer f9176r;

    /* renamed from: s, reason: collision with root package name */
    public Uri f9177s;

    /* renamed from: t, reason: collision with root package name */
    public int f9178t;

    /* renamed from: u, reason: collision with root package name */
    public int f9179u;

    /* renamed from: v, reason: collision with root package name */
    public int f9180v;

    /* renamed from: w, reason: collision with root package name */
    public C0377Ud f9181w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f9182x;

    /* renamed from: y, reason: collision with root package name */
    public int f9183y;

    /* renamed from: z, reason: collision with root package name */
    public C0347Pd f9184z;

    static {
        HashMap hashMap = new HashMap();
        f9168C = hashMap;
        hashMap.put(-1004, "MEDIA_ERROR_IO");
        hashMap.put(-1007, "MEDIA_ERROR_MALFORMED");
        hashMap.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        hashMap.put(-110, "MEDIA_ERROR_TIMED_OUT");
        hashMap.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        hashMap.put(100, "MEDIA_ERROR_SERVER_DIED");
        hashMap.put(1, "MEDIA_ERROR_UNKNOWN");
        hashMap.put(1, "MEDIA_INFO_UNKNOWN");
        hashMap.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        hashMap.put(701, "MEDIA_INFO_BUFFERING_START");
        hashMap.put(702, "MEDIA_INFO_BUFFERING_END");
        hashMap.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        hashMap.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        hashMap.put(802, "MEDIA_INFO_METADATA_UPDATE");
        hashMap.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        hashMap.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public TextureViewSurfaceTextureListenerC0323Ld(Context context, C0354Qe c0354Qe, boolean z5, boolean z6, C0389Wd c0389Wd) {
        super(context);
        this.f9174p = 0;
        this.f9175q = 0;
        this.f9169A = false;
        this.f9170B = null;
        setSurfaceTextureListener(this);
        this.f9171m = c0354Qe;
        this.f9172n = c0389Wd;
        this.f9182x = z5;
        this.f9173o = z6;
        C1425x7 c1425x7 = c0389Wd.f10792d;
        C1513z7 c1513z7 = c0389Wd.e;
        L.s(c1513z7, c1425x7, "vpc2");
        c0389Wd.f10795i = true;
        c1513z7.b("vpn", r());
        c0389Wd.f10800n = this;
    }

    public final void E() {
        SurfaceTexture surfaceTexture;
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture2 = getSurfaceTexture();
        if (this.f9177s != null && surfaceTexture2 != null) {
            F(false);
            try {
                P2.e eVar = A1.r.f67A.f84s;
                MediaPlayer mediaPlayer = new MediaPlayer();
                this.f9176r = mediaPlayer;
                mediaPlayer.setOnBufferingUpdateListener(this);
                this.f9176r.setOnCompletionListener(this);
                this.f9176r.setOnErrorListener(this);
                this.f9176r.setOnInfoListener(this);
                this.f9176r.setOnPreparedListener(this);
                this.f9176r.setOnVideoSizeChangedListener(this);
                this.f9180v = 0;
                if (this.f9182x) {
                    C0377Ud c0377Ud = new C0377Ud(getContext());
                    this.f9181w = c0377Ud;
                    int width = getWidth();
                    int height = getHeight();
                    c0377Ud.f10436w = width;
                    c0377Ud.f10435v = height;
                    c0377Ud.f10438y = surfaceTexture2;
                    this.f9181w.start();
                    C0377Ud c0377Ud2 = this.f9181w;
                    if (c0377Ud2.f10438y == null) {
                        surfaceTexture = null;
                    } else {
                        try {
                            c0377Ud2.f10416D.await();
                        } catch (InterruptedException unused) {
                        }
                        surfaceTexture = c0377Ud2.f10437x;
                    }
                    if (surfaceTexture != null) {
                        surfaceTexture2 = surfaceTexture;
                    } else {
                        this.f9181w.c();
                        this.f9181w = null;
                    }
                }
                this.f9176r.setDataSource(getContext(), this.f9177s);
                this.f9176r.setSurface(new Surface(surfaceTexture2));
                this.f9176r.setAudioStreamType(3);
                this.f9176r.setScreenOnWhilePlaying(true);
                this.f9176r.prepareAsync();
                G(1);
            } catch (IOException | IllegalArgumentException | IllegalStateException unused2) {
                "Failed to initialize MediaPlayer at ".concat(String.valueOf(this.f9177s));
                E1.k.j(5);
                onError(this.f9176r, 1, 0);
            }
        }
    }

    public final void F(boolean z5) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView release");
        C0377Ud c0377Ud = this.f9181w;
        if (c0377Ud != null) {
            c0377Ud.c();
            this.f9181w = null;
        }
        MediaPlayer mediaPlayer = this.f9176r;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f9176r.release();
            this.f9176r = null;
            G(0);
            if (z5) {
                this.f9175q = 0;
            }
        }
    }

    public final void G(int i6) {
        C0401Yd c0401Yd = this.f9336l;
        C0389Wd c0389Wd = this.f9172n;
        if (i6 == 3) {
            c0389Wd.f10799m = true;
            if (c0389Wd.f10796j && !c0389Wd.f10797k) {
                L.s(c0389Wd.e, c0389Wd.f10792d, "vfp2");
                c0389Wd.f10797k = true;
            }
            c0401Yd.f11052d = true;
            c0401Yd.a();
        } else if (this.f9174p == 3) {
            c0389Wd.f10799m = false;
            c0401Yd.f11052d = false;
            c0401Yd.a();
        }
        this.f9174p = i6;
    }

    public final boolean H() {
        int i6;
        return (this.f9176r == null || (i6 = this.f9174p) == -1 || i6 == 0 || i6 == 1) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int i() {
        if (H()) {
            return this.f9176r.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int j() {
        PersistableBundle metrics;
        if (Build.VERSION.SDK_INT >= 26 && H()) {
            metrics = this.f9176r.getMetrics();
            return metrics.getInt("android.media.mediaplayer.dropped");
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int k() {
        if (H()) {
            return this.f9176r.getDuration();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int l() {
        MediaPlayer mediaPlayer = this.f9176r;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0395Xd
    public final void m() {
        float f6;
        C0401Yd c0401Yd = this.f9336l;
        float f7 = 0.0f;
        if (c0401Yd.e) {
            f6 = 0.0f;
        } else {
            f6 = c0401Yd.f11053f;
        }
        if (c0401Yd.f11051c) {
            f7 = f6;
        }
        MediaPlayer mediaPlayer = this.f9176r;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(f7, f7);
            } catch (IllegalStateException unused) {
            }
        } else {
            E1.k.h("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final int n() {
        MediaPlayer mediaPlayer = this.f9176r;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final long o() {
        return 0L;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i6) {
        this.f9180v = i6;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView completion");
        G(5);
        this.f9175q = 5;
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0311Jd(this, 0));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i6, int i7) {
        HashMap hashMap = f9168C;
        String str = (String) hashMap.get(Integer.valueOf(i6));
        String str2 = (String) hashMap.get(Integer.valueOf(i7));
        E1.k.h("AdMediaPlayerView MediaPlayer error: " + str + ":" + str2);
        G(-1);
        this.f9175q = -1;
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC1022o(this, str, str2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i6, int i7) {
        HashMap hashMap = f9168C;
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView MediaPlayer info: " + ((String) hashMap.get(Integer.valueOf(i6))) + ":" + ((String) hashMap.get(Integer.valueOf(i7))));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r1 > r6) goto L30;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i6, int i7) {
        int i8;
        int defaultSize = View.getDefaultSize(this.f9178t, i6);
        int defaultSize2 = View.getDefaultSize(this.f9179u, i7);
        if (this.f9178t > 0 && this.f9179u > 0 && this.f9181w == null) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i7);
            if (mode == 1073741824) {
                if (mode2 == 1073741824) {
                    int i9 = this.f9178t;
                    int i10 = i9 * size2;
                    int i11 = this.f9179u;
                    int i12 = size * i11;
                    if (i10 < i12) {
                        defaultSize = i10 / i11;
                        defaultSize2 = size2;
                    } else {
                        if (i10 > i12) {
                            defaultSize2 = i12 / i9;
                            defaultSize = size;
                        }
                        defaultSize = size;
                        defaultSize2 = size2;
                    }
                } else {
                    mode = 1073741824;
                }
            }
            if (mode == 1073741824) {
                int i13 = (this.f9179u * size) / this.f9178t;
                if (mode2 != Integer.MIN_VALUE || i13 <= size2) {
                    defaultSize2 = i13;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i8 = (this.f9178t * size2) / this.f9179u;
                    if (mode == Integer.MIN_VALUE) {
                    }
                } else {
                    int i14 = this.f9178t;
                    int i15 = this.f9179u;
                    if (mode2 == Integer.MIN_VALUE && i15 > size2) {
                        i8 = (size2 * i14) / i15;
                    } else {
                        i8 = i14;
                        size2 = i15;
                    }
                    if (mode == Integer.MIN_VALUE && i8 > size) {
                        defaultSize2 = (i15 * size) / i14;
                        defaultSize = size;
                    }
                }
                defaultSize = i8;
                defaultSize2 = size2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        C0377Ud c0377Ud = this.f9181w;
        if (c0377Ud != null) {
            c0377Ud.b(defaultSize, defaultSize2);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView prepared");
        G(2);
        C0389Wd c0389Wd = this.f9172n;
        if (c0389Wd.f10795i && !c0389Wd.f10796j) {
            L.s(c0389Wd.e, c0389Wd.f10792d, "vfr2");
            c0389Wd.f10796j = true;
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new Rv(this, mediaPlayer, 13, false));
        this.f9178t = mediaPlayer.getVideoWidth();
        this.f9179u = mediaPlayer.getVideoHeight();
        int i6 = this.f9183y;
        if (i6 != 0) {
            u(i6);
        }
        if (this.f9173o && H() && this.f9176r.getCurrentPosition() > 0 && this.f9175q != 3) {
            com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView nudging MediaPlayer");
            MediaPlayer mediaPlayer2 = this.f9176r;
            if (mediaPlayer2 != null) {
                try {
                    mediaPlayer2.setVolume(0.0f, 0.0f);
                } catch (IllegalStateException unused) {
                }
            } else {
                E1.k.h("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            }
            this.f9176r.start();
            int currentPosition = this.f9176r.getCurrentPosition();
            A1.r.f67A.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            while (H() && this.f9176r.getCurrentPosition() == currentPosition) {
                A1.r.f67A.f75j.getClass();
                if (System.currentTimeMillis() - currentTimeMillis > 250) {
                    break;
                }
            }
            this.f9176r.pause();
            m();
        }
        E1.k.g("AdMediaPlayerView stream dimensions: " + this.f9178t + " x " + this.f9179u);
        if (this.f9175q == 3) {
            t();
        }
        m();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView surface created");
        E();
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0311Jd(this, 1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.f9176r;
        if (mediaPlayer != null && this.f9183y == 0) {
            this.f9183y = mediaPlayer.getCurrentPosition();
        }
        C0377Ud c0377Ud = this.f9181w;
        if (c0377Ud != null) {
            c0377Ud.c();
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0311Jd(this, 2));
        F(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView surface changed");
        int i8 = this.f9175q;
        boolean z5 = false;
        if (this.f9178t == i6 && this.f9179u == i7) {
            z5 = true;
        }
        if (this.f9176r != null && i8 == 3 && z5) {
            int i9 = this.f9183y;
            if (i9 != 0) {
                u(i9);
            }
            t();
        }
        C0377Ud c0377Ud = this.f9181w;
        if (c0377Ud != null) {
            c0377Ud.b(i6, i7);
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0317Kd(this, i6, i7, 0));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f9172n.b(this);
        this.f9335k.a(surfaceTexture, this.f9184z);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i6, int i7) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView size changed: " + i6 + " x " + i7);
        this.f9178t = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.f9179u = videoHeight;
        if (this.f9178t != 0 && videoHeight != 0) {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView window visibility changed to " + i6);
        com.google.android.gms.ads.internal.util.J.f6997l.post(new G0.n(i6, 6, this));
        super.onWindowVisibilityChanged(i6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final long p() {
        if (this.f9170B != null) {
            return (q() * this.f9180v) / 100;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final long q() {
        if (this.f9170B != null) {
            return k() * this.f9170B.intValue();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final String r() {
        return "MediaPlayer".concat(true != this.f9182x ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void s() {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView pause");
        if (H() && this.f9176r.isPlaying()) {
            this.f9176r.pause();
            G(4);
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0311Jd(this, 4));
        }
        this.f9175q = 4;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void t() {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView play");
        if (H()) {
            this.f9176r.start();
            G(3);
            this.f9335k.f10150c = true;
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0311Jd(this, 3));
        }
        this.f9175q = 3;
    }

    @Override // android.view.View
    public final String toString() {
        return Up.o(TextureViewSurfaceTextureListenerC0323Ld.class.getName(), "@", Integer.toHexString(hashCode()));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void u(int i6) {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView seek " + i6);
        if (H()) {
            this.f9176r.seekTo(i6);
            this.f9183y = 0;
        } else {
            this.f9183y = i6;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void v(C0347Pd c0347Pd) {
        this.f9184z = c0347Pd;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void w(String str) {
        Uri parse = Uri.parse(str);
        C0809j6 b2 = C0809j6.b(parse);
        if (b2 != null && b2.f12594k == null) {
            return;
        }
        if (b2 != null) {
            parse = Uri.parse(b2.f12594k);
        }
        this.f9177s = parse;
        this.f9183y = 0;
        E();
        requestLayout();
        invalidate();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void x() {
        com.google.android.gms.ads.internal.util.E.k("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.f9176r;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f9176r.release();
            this.f9176r = null;
            G(0);
            this.f9175q = 0;
        }
        this.f9172n.a();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0329Md
    public final void y(float f6, float f7) {
        C0377Ud c0377Ud = this.f9181w;
        if (c0377Ud != null) {
            c0377Ud.d(f6, f7);
        }
    }
}
