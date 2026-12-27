package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.media.AudioManager;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.RoundedImageView;
import com.luutinhit.launcher6.util.TextViewCustomFont;

/* loaded from: classes.dex */
public abstract class MusicWidget extends D3.d implements L, w3.X {

    /* renamed from: v1, reason: collision with root package name */
    public static final /* synthetic */ int f18705v1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public final int f18706b1;

    /* renamed from: c1, reason: collision with root package name */
    public final int f18707c1;

    /* renamed from: d1, reason: collision with root package name */
    public final Handler f18708d1;

    /* renamed from: e1, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.G f18709e1;

    /* renamed from: f1, reason: collision with root package name */
    public final View f18710f1;

    /* renamed from: g1, reason: collision with root package name */
    public final RoundedImageView f18711g1;
    public final TextViewCustomFont h1;

    /* renamed from: i1, reason: collision with root package name */
    public final TextViewCustomFont f18712i1;
    public final ProgressBar j1;

    /* renamed from: k1, reason: collision with root package name */
    public final AppCompatImageView f18713k1;

    /* renamed from: l1, reason: collision with root package name */
    public final AppCompatImageView f18714l1;
    public final AppCompatImageView m1;

    /* renamed from: n1, reason: collision with root package name */
    public final TextViewCustomFont f18715n1;

    /* renamed from: o1, reason: collision with root package name */
    public boolean f18716o1;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f18717p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f18718q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f18719r1;

    /* renamed from: s1, reason: collision with root package name */
    public M f18720s1;

    /* renamed from: t1, reason: collision with root package name */
    public View.OnClickListener f18721t1;

    /* renamed from: u1, reason: collision with root package name */
    public final G f18722u1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View$OnClickListener, com.luutinhit.launcher6.leftpage.widgets.G] */
    public MusicWidget(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6);
        int i8;
        this.f18718q1 = false;
        this.f18719r1 = false;
        final int i9 = 0;
        ?? r42 = new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.G

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ MusicWidget f18646l;

            {
                this.f18646l = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:53:0x00a1 A[Catch: all -> 0x00a5, TryCatch #3 {all -> 0x00a5, blocks: (B:40:0x007f, B:42:0x008b, B:53:0x00a1, B:58:0x00a7), top: B:39:0x007f }] */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                boolean z5;
                MusicWidget musicWidget = this.f18646l;
                switch (i9) {
                    case 0:
                        int i10 = MusicWidget.f18705v1;
                        if (musicWidget.q0()) {
                            View.OnClickListener onClickListener = musicWidget.f18721t1;
                            if (onClickListener != null) {
                                onClickListener.onClick(musicWidget);
                                return;
                            }
                            return;
                        }
                        Launcher l2 = w3.j0.l(musicWidget.getContext());
                        if (l2 == null || !l2.isShaking()) {
                            N.g(musicWidget.getContext()).k(musicWidget.getContext());
                            return;
                        }
                        return;
                    case 1:
                        int i11 = MusicWidget.f18705v1;
                        if (musicWidget.J0()) {
                            N g = N.g(musicWidget.getContext());
                            MediaController mediaController = g.g;
                            if (mediaController != null) {
                                try {
                                    mediaController.getTransportControls().skipToPrevious();
                                    return;
                                } catch (Throwable unused) {
                                }
                            }
                            g.d(88);
                            return;
                        }
                        return;
                    case 2:
                        int i12 = MusicWidget.f18705v1;
                        if (musicWidget.J0()) {
                            N g5 = N.g(musicWidget.getContext());
                            Context context2 = musicWidget.getContext();
                            MediaController mediaController2 = g5.g;
                            if (mediaController2 != null) {
                                try {
                                    PlaybackState playbackState = mediaController2.getPlaybackState();
                                    MediaController.TransportControls transportControls = g5.g.getTransportControls();
                                    if (playbackState != null) {
                                        int state = playbackState.getState();
                                        if (state != 3 && state != 6 && state != 4 && state != 5) {
                                            z5 = false;
                                            if (z5) {
                                                transportControls.pause();
                                                return;
                                            }
                                        }
                                        z5 = true;
                                        if (z5) {
                                        }
                                    }
                                    transportControls.play();
                                    return;
                                } catch (Throwable th) {
                                    th.getMessage();
                                }
                            }
                            try {
                                AudioManager audioManager = (AudioManager) g5.f18724a.getSystemService("audio");
                                if (audioManager != null) {
                                    long uptimeMillis = SystemClock.uptimeMillis();
                                    audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, 85, 0));
                                    audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 1, 85, 0));
                                    return;
                                }
                            } catch (Throwable unused2) {
                            }
                            g5.k(context2);
                            return;
                        }
                        return;
                    case 3:
                        int i13 = MusicWidget.f18705v1;
                        if (musicWidget.J0()) {
                            N g6 = N.g(musicWidget.getContext());
                            MediaController mediaController3 = g6.g;
                            if (mediaController3 != null) {
                                try {
                                    mediaController3.getTransportControls().skipToNext();
                                    return;
                                } catch (Throwable unused3) {
                                }
                            }
                            g6.d(87);
                            return;
                        }
                        return;
                    default:
                        int i14 = MusicWidget.f18705v1;
                        if (musicWidget.J0()) {
                            N g7 = N.g(musicWidget.getContext());
                            Context context3 = musicWidget.getContext();
                            if (context3 != null) {
                                g7.getClass();
                            } else {
                                context3 = g7.f18724a;
                            }
                            try {
                                Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                                intent.addFlags(268435456);
                                context3.startActivity(intent);
                                return;
                            } catch (Throwable th2) {
                                try {
                                    Intent intent2 = new Intent("android.settings.SETTINGS");
                                    intent2.addFlags(268435456);
                                    context3.startActivity(intent2);
                                } catch (Throwable unused4) {
                                }
                                th2.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        };
        this.f18722u1 = r42;
        this.f18706b1 = i7;
        this.f18707c1 = getDefaultWidgetPadding();
        this.f18716o1 = o0();
        if (i7 == 2) {
            this.f18708d1 = new Handler(Looper.getMainLooper());
            this.f18709e1 = new com.google.android.gms.ads.internal.util.G(2, this);
        } else {
            this.f18708d1 = null;
            this.f18709e1 = null;
        }
        if (i7 == 2) {
            i8 = R.layout.music_widget_4x2;
        } else {
            i8 = R.layout.music_widget_2x2;
        }
        LayoutInflater.from(context).inflate(i8, (ViewGroup) this, true);
        this.f18710f1 = findViewById(R.id.music_widget_content);
        this.f18711g1 = (RoundedImageView) findViewById(R.id.music_album_art);
        this.h1 = (TextViewCustomFont) findViewById(R.id.music_title);
        this.f18712i1 = (TextViewCustomFont) findViewById(R.id.music_artist);
        this.j1 = (ProgressBar) findViewById(R.id.music_progress_bar);
        this.f18713k1 = (AppCompatImageView) findViewById(R.id.music_btn_prev);
        this.f18714l1 = (AppCompatImageView) findViewById(R.id.music_btn_play_pause);
        this.m1 = (AppCompatImageView) findViewById(R.id.music_btn_next);
        this.f18715n1 = (TextViewCustomFont) findViewById(R.id.music_enable_access_btn);
        super.setOnClickListener(r42);
        View view = this.f18710f1;
        if (view != 0 && view != this) {
            view.setOnClickListener(r42);
        }
        AppCompatImageView appCompatImageView = this.f18713k1;
        if (appCompatImageView != null) {
            final int i10 = 1;
            appCompatImageView.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.G

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ MusicWidget f18646l;

                {
                    this.f18646l = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:53:0x00a1 A[Catch: all -> 0x00a5, TryCatch #3 {all -> 0x00a5, blocks: (B:40:0x007f, B:42:0x008b, B:53:0x00a1, B:58:0x00a7), top: B:39:0x007f }] */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    boolean z5;
                    MusicWidget musicWidget = this.f18646l;
                    switch (i10) {
                        case 0:
                            int i102 = MusicWidget.f18705v1;
                            if (musicWidget.q0()) {
                                View.OnClickListener onClickListener = musicWidget.f18721t1;
                                if (onClickListener != null) {
                                    onClickListener.onClick(musicWidget);
                                    return;
                                }
                                return;
                            }
                            Launcher l2 = w3.j0.l(musicWidget.getContext());
                            if (l2 == null || !l2.isShaking()) {
                                N.g(musicWidget.getContext()).k(musicWidget.getContext());
                                return;
                            }
                            return;
                        case 1:
                            int i11 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g = N.g(musicWidget.getContext());
                                MediaController mediaController = g.g;
                                if (mediaController != null) {
                                    try {
                                        mediaController.getTransportControls().skipToPrevious();
                                        return;
                                    } catch (Throwable unused) {
                                    }
                                }
                                g.d(88);
                                return;
                            }
                            return;
                        case 2:
                            int i12 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g5 = N.g(musicWidget.getContext());
                                Context context2 = musicWidget.getContext();
                                MediaController mediaController2 = g5.g;
                                if (mediaController2 != null) {
                                    try {
                                        PlaybackState playbackState = mediaController2.getPlaybackState();
                                        MediaController.TransportControls transportControls = g5.g.getTransportControls();
                                        if (playbackState != null) {
                                            int state = playbackState.getState();
                                            if (state != 3 && state != 6 && state != 4 && state != 5) {
                                                z5 = false;
                                                if (z5) {
                                                    transportControls.pause();
                                                    return;
                                                }
                                            }
                                            z5 = true;
                                            if (z5) {
                                            }
                                        }
                                        transportControls.play();
                                        return;
                                    } catch (Throwable th) {
                                        th.getMessage();
                                    }
                                }
                                try {
                                    AudioManager audioManager = (AudioManager) g5.f18724a.getSystemService("audio");
                                    if (audioManager != null) {
                                        long uptimeMillis = SystemClock.uptimeMillis();
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, 85, 0));
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 1, 85, 0));
                                        return;
                                    }
                                } catch (Throwable unused2) {
                                }
                                g5.k(context2);
                                return;
                            }
                            return;
                        case 3:
                            int i13 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g6 = N.g(musicWidget.getContext());
                                MediaController mediaController3 = g6.g;
                                if (mediaController3 != null) {
                                    try {
                                        mediaController3.getTransportControls().skipToNext();
                                        return;
                                    } catch (Throwable unused3) {
                                    }
                                }
                                g6.d(87);
                                return;
                            }
                            return;
                        default:
                            int i14 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g7 = N.g(musicWidget.getContext());
                                Context context3 = musicWidget.getContext();
                                if (context3 != null) {
                                    g7.getClass();
                                } else {
                                    context3 = g7.f18724a;
                                }
                                try {
                                    Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                                    intent.addFlags(268435456);
                                    context3.startActivity(intent);
                                    return;
                                } catch (Throwable th2) {
                                    try {
                                        Intent intent2 = new Intent("android.settings.SETTINGS");
                                        intent2.addFlags(268435456);
                                        context3.startActivity(intent2);
                                    } catch (Throwable unused4) {
                                    }
                                    th2.getMessage();
                                    return;
                                }
                            }
                            return;
                    }
                }
            });
        }
        AppCompatImageView appCompatImageView2 = this.f18714l1;
        if (appCompatImageView2 != null) {
            final int i11 = 2;
            appCompatImageView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.G

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ MusicWidget f18646l;

                {
                    this.f18646l = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:53:0x00a1 A[Catch: all -> 0x00a5, TryCatch #3 {all -> 0x00a5, blocks: (B:40:0x007f, B:42:0x008b, B:53:0x00a1, B:58:0x00a7), top: B:39:0x007f }] */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    boolean z5;
                    MusicWidget musicWidget = this.f18646l;
                    switch (i11) {
                        case 0:
                            int i102 = MusicWidget.f18705v1;
                            if (musicWidget.q0()) {
                                View.OnClickListener onClickListener = musicWidget.f18721t1;
                                if (onClickListener != null) {
                                    onClickListener.onClick(musicWidget);
                                    return;
                                }
                                return;
                            }
                            Launcher l2 = w3.j0.l(musicWidget.getContext());
                            if (l2 == null || !l2.isShaking()) {
                                N.g(musicWidget.getContext()).k(musicWidget.getContext());
                                return;
                            }
                            return;
                        case 1:
                            int i112 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g = N.g(musicWidget.getContext());
                                MediaController mediaController = g.g;
                                if (mediaController != null) {
                                    try {
                                        mediaController.getTransportControls().skipToPrevious();
                                        return;
                                    } catch (Throwable unused) {
                                    }
                                }
                                g.d(88);
                                return;
                            }
                            return;
                        case 2:
                            int i12 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g5 = N.g(musicWidget.getContext());
                                Context context2 = musicWidget.getContext();
                                MediaController mediaController2 = g5.g;
                                if (mediaController2 != null) {
                                    try {
                                        PlaybackState playbackState = mediaController2.getPlaybackState();
                                        MediaController.TransportControls transportControls = g5.g.getTransportControls();
                                        if (playbackState != null) {
                                            int state = playbackState.getState();
                                            if (state != 3 && state != 6 && state != 4 && state != 5) {
                                                z5 = false;
                                                if (z5) {
                                                    transportControls.pause();
                                                    return;
                                                }
                                            }
                                            z5 = true;
                                            if (z5) {
                                            }
                                        }
                                        transportControls.play();
                                        return;
                                    } catch (Throwable th) {
                                        th.getMessage();
                                    }
                                }
                                try {
                                    AudioManager audioManager = (AudioManager) g5.f18724a.getSystemService("audio");
                                    if (audioManager != null) {
                                        long uptimeMillis = SystemClock.uptimeMillis();
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, 85, 0));
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 1, 85, 0));
                                        return;
                                    }
                                } catch (Throwable unused2) {
                                }
                                g5.k(context2);
                                return;
                            }
                            return;
                        case 3:
                            int i13 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g6 = N.g(musicWidget.getContext());
                                MediaController mediaController3 = g6.g;
                                if (mediaController3 != null) {
                                    try {
                                        mediaController3.getTransportControls().skipToNext();
                                        return;
                                    } catch (Throwable unused3) {
                                    }
                                }
                                g6.d(87);
                                return;
                            }
                            return;
                        default:
                            int i14 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g7 = N.g(musicWidget.getContext());
                                Context context3 = musicWidget.getContext();
                                if (context3 != null) {
                                    g7.getClass();
                                } else {
                                    context3 = g7.f18724a;
                                }
                                try {
                                    Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                                    intent.addFlags(268435456);
                                    context3.startActivity(intent);
                                    return;
                                } catch (Throwable th2) {
                                    try {
                                        Intent intent2 = new Intent("android.settings.SETTINGS");
                                        intent2.addFlags(268435456);
                                        context3.startActivity(intent2);
                                    } catch (Throwable unused4) {
                                    }
                                    th2.getMessage();
                                    return;
                                }
                            }
                            return;
                    }
                }
            });
        }
        AppCompatImageView appCompatImageView3 = this.m1;
        if (appCompatImageView3 != null) {
            final int i12 = 3;
            appCompatImageView3.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.G

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ MusicWidget f18646l;

                {
                    this.f18646l = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:53:0x00a1 A[Catch: all -> 0x00a5, TryCatch #3 {all -> 0x00a5, blocks: (B:40:0x007f, B:42:0x008b, B:53:0x00a1, B:58:0x00a7), top: B:39:0x007f }] */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    boolean z5;
                    MusicWidget musicWidget = this.f18646l;
                    switch (i12) {
                        case 0:
                            int i102 = MusicWidget.f18705v1;
                            if (musicWidget.q0()) {
                                View.OnClickListener onClickListener = musicWidget.f18721t1;
                                if (onClickListener != null) {
                                    onClickListener.onClick(musicWidget);
                                    return;
                                }
                                return;
                            }
                            Launcher l2 = w3.j0.l(musicWidget.getContext());
                            if (l2 == null || !l2.isShaking()) {
                                N.g(musicWidget.getContext()).k(musicWidget.getContext());
                                return;
                            }
                            return;
                        case 1:
                            int i112 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g = N.g(musicWidget.getContext());
                                MediaController mediaController = g.g;
                                if (mediaController != null) {
                                    try {
                                        mediaController.getTransportControls().skipToPrevious();
                                        return;
                                    } catch (Throwable unused) {
                                    }
                                }
                                g.d(88);
                                return;
                            }
                            return;
                        case 2:
                            int i122 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g5 = N.g(musicWidget.getContext());
                                Context context2 = musicWidget.getContext();
                                MediaController mediaController2 = g5.g;
                                if (mediaController2 != null) {
                                    try {
                                        PlaybackState playbackState = mediaController2.getPlaybackState();
                                        MediaController.TransportControls transportControls = g5.g.getTransportControls();
                                        if (playbackState != null) {
                                            int state = playbackState.getState();
                                            if (state != 3 && state != 6 && state != 4 && state != 5) {
                                                z5 = false;
                                                if (z5) {
                                                    transportControls.pause();
                                                    return;
                                                }
                                            }
                                            z5 = true;
                                            if (z5) {
                                            }
                                        }
                                        transportControls.play();
                                        return;
                                    } catch (Throwable th) {
                                        th.getMessage();
                                    }
                                }
                                try {
                                    AudioManager audioManager = (AudioManager) g5.f18724a.getSystemService("audio");
                                    if (audioManager != null) {
                                        long uptimeMillis = SystemClock.uptimeMillis();
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, 85, 0));
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 1, 85, 0));
                                        return;
                                    }
                                } catch (Throwable unused2) {
                                }
                                g5.k(context2);
                                return;
                            }
                            return;
                        case 3:
                            int i13 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g6 = N.g(musicWidget.getContext());
                                MediaController mediaController3 = g6.g;
                                if (mediaController3 != null) {
                                    try {
                                        mediaController3.getTransportControls().skipToNext();
                                        return;
                                    } catch (Throwable unused3) {
                                    }
                                }
                                g6.d(87);
                                return;
                            }
                            return;
                        default:
                            int i14 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g7 = N.g(musicWidget.getContext());
                                Context context3 = musicWidget.getContext();
                                if (context3 != null) {
                                    g7.getClass();
                                } else {
                                    context3 = g7.f18724a;
                                }
                                try {
                                    Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                                    intent.addFlags(268435456);
                                    context3.startActivity(intent);
                                    return;
                                } catch (Throwable th2) {
                                    try {
                                        Intent intent2 = new Intent("android.settings.SETTINGS");
                                        intent2.addFlags(268435456);
                                        context3.startActivity(intent2);
                                    } catch (Throwable unused4) {
                                    }
                                    th2.getMessage();
                                    return;
                                }
                            }
                            return;
                    }
                }
            });
        }
        TextViewCustomFont textViewCustomFont = this.f18715n1;
        if (textViewCustomFont != null) {
            final int i13 = 4;
            textViewCustomFont.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.leftpage.widgets.G

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ MusicWidget f18646l;

                {
                    this.f18646l = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:53:0x00a1 A[Catch: all -> 0x00a5, TryCatch #3 {all -> 0x00a5, blocks: (B:40:0x007f, B:42:0x008b, B:53:0x00a1, B:58:0x00a7), top: B:39:0x007f }] */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onClick(View view2) {
                    boolean z5;
                    MusicWidget musicWidget = this.f18646l;
                    switch (i13) {
                        case 0:
                            int i102 = MusicWidget.f18705v1;
                            if (musicWidget.q0()) {
                                View.OnClickListener onClickListener = musicWidget.f18721t1;
                                if (onClickListener != null) {
                                    onClickListener.onClick(musicWidget);
                                    return;
                                }
                                return;
                            }
                            Launcher l2 = w3.j0.l(musicWidget.getContext());
                            if (l2 == null || !l2.isShaking()) {
                                N.g(musicWidget.getContext()).k(musicWidget.getContext());
                                return;
                            }
                            return;
                        case 1:
                            int i112 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g = N.g(musicWidget.getContext());
                                MediaController mediaController = g.g;
                                if (mediaController != null) {
                                    try {
                                        mediaController.getTransportControls().skipToPrevious();
                                        return;
                                    } catch (Throwable unused) {
                                    }
                                }
                                g.d(88);
                                return;
                            }
                            return;
                        case 2:
                            int i122 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g5 = N.g(musicWidget.getContext());
                                Context context2 = musicWidget.getContext();
                                MediaController mediaController2 = g5.g;
                                if (mediaController2 != null) {
                                    try {
                                        PlaybackState playbackState = mediaController2.getPlaybackState();
                                        MediaController.TransportControls transportControls = g5.g.getTransportControls();
                                        if (playbackState != null) {
                                            int state = playbackState.getState();
                                            if (state != 3 && state != 6 && state != 4 && state != 5) {
                                                z5 = false;
                                                if (z5) {
                                                    transportControls.pause();
                                                    return;
                                                }
                                            }
                                            z5 = true;
                                            if (z5) {
                                            }
                                        }
                                        transportControls.play();
                                        return;
                                    } catch (Throwable th) {
                                        th.getMessage();
                                    }
                                }
                                try {
                                    AudioManager audioManager = (AudioManager) g5.f18724a.getSystemService("audio");
                                    if (audioManager != null) {
                                        long uptimeMillis = SystemClock.uptimeMillis();
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, 85, 0));
                                        audioManager.dispatchMediaKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 1, 85, 0));
                                        return;
                                    }
                                } catch (Throwable unused2) {
                                }
                                g5.k(context2);
                                return;
                            }
                            return;
                        case 3:
                            int i132 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g6 = N.g(musicWidget.getContext());
                                MediaController mediaController3 = g6.g;
                                if (mediaController3 != null) {
                                    try {
                                        mediaController3.getTransportControls().skipToNext();
                                        return;
                                    } catch (Throwable unused3) {
                                    }
                                }
                                g6.d(87);
                                return;
                            }
                            return;
                        default:
                            int i14 = MusicWidget.f18705v1;
                            if (musicWidget.J0()) {
                                N g7 = N.g(musicWidget.getContext());
                                Context context3 = musicWidget.getContext();
                                if (context3 != null) {
                                    g7.getClass();
                                } else {
                                    context3 = g7.f18724a;
                                }
                                try {
                                    Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                                    intent.addFlags(268435456);
                                    context3.startActivity(intent);
                                    return;
                                } catch (Throwable th2) {
                                    try {
                                        Intent intent2 = new Intent("android.settings.SETTINGS");
                                        intent2.addFlags(268435456);
                                        context3.startActivity(intent2);
                                    } catch (Throwable unused4) {
                                    }
                                    th2.getMessage();
                                    return;
                                }
                            }
                            return;
                    }
                }
            });
        }
        I0();
        L0();
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            m0(Launcher.isUseLiquidGlass);
            L();
            I0();
            if (B()) {
                G();
            }
        }
    }

    public final void I0() {
        int l2;
        int l5;
        int l6;
        int i6;
        int i7;
        int l7;
        View view = this.f18710f1;
        if (view != null) {
            boolean z5 = true;
            float x02 = x0(this.f18706b1, view, true, this.f18707c1);
            boolean B5 = B();
            this.f18717p1 = B5;
            boolean o02 = o0();
            D3.d.l0(this.f18710f1, B5, o02, x02);
            if (!B5 && !o02) {
                z5 = false;
            }
            if (z5) {
                l2 = -1;
            } else {
                l2 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_title_light);
            }
            if (z5) {
                l5 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_subtitle_dark);
            } else {
                l5 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_subtitle_light);
            }
            TextViewCustomFont textViewCustomFont = this.h1;
            if (textViewCustomFont != null) {
                textViewCustomFont.setTextColor(l2);
            }
            TextViewCustomFont textViewCustomFont2 = this.f18712i1;
            if (textViewCustomFont2 != null) {
                textViewCustomFont2.setTextColor(l5);
            }
            ColorStateList valueOf = ColorStateList.valueOf(l2);
            AppCompatImageView appCompatImageView = this.f18713k1;
            if (appCompatImageView != null) {
                android.support.v4.media.session.i.H(appCompatImageView, valueOf);
            }
            AppCompatImageView appCompatImageView2 = this.f18714l1;
            if (appCompatImageView2 != null) {
                android.support.v4.media.session.i.H(appCompatImageView2, valueOf);
            }
            AppCompatImageView appCompatImageView3 = this.m1;
            if (appCompatImageView3 != null) {
                android.support.v4.media.session.i.H(appCompatImageView3, valueOf);
            }
            if (this.j1 != null) {
                Context context = getContext();
                if (z5) {
                    i7 = R.color.widget_music_progress_bg_dark;
                } else {
                    i7 = R.color.widget_music_progress_bg_light;
                }
                this.j1.setProgressBackgroundTintList(ColorStateList.valueOf(android.support.v4.media.session.i.l(context, i7)));
                M m5 = this.f18720s1;
                if (m5 != null) {
                    l7 = m5.f18668k;
                } else {
                    l7 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_accent_default);
                }
                this.j1.setProgressTintList(ColorStateList.valueOf(l7));
            }
            RoundedImageView roundedImageView = this.f18711g1;
            if (roundedImageView != null) {
                if (z5) {
                    i6 = 620756991;
                } else {
                    i6 = 335544320;
                }
                roundedImageView.setBackgroundColor(i6);
            }
            TextViewCustomFont textViewCustomFont3 = this.f18715n1;
            if (textViewCustomFont3 != null) {
                M m6 = this.f18720s1;
                if (m6 != null) {
                    l6 = m6.f18668k;
                } else {
                    l6 = android.support.v4.media.session.i.l(getContext(), R.color.widget_music_accent_default);
                }
                textViewCustomFont3.setTextColor(l6);
            }
        }
    }

    public final boolean J0() {
        if (q0()) {
            View.OnClickListener onClickListener = this.f18721t1;
            if (onClickListener != null) {
                onClickListener.onClick(this);
            }
            return false;
        }
        Launcher l2 = w3.j0.l(getContext());
        if (l2 != null && l2.isShaking()) {
            return false;
        }
        return true;
    }

    public final void K0(M m5) {
        int i6;
        int i7;
        int i8;
        this.f18720s1 = m5;
        if (q0()) {
            return;
        }
        TextViewCustomFont textViewCustomFont = this.h1;
        if (textViewCustomFont != null) {
            if (!m5.f18660a) {
                textViewCustomFont.setText(R.string.widget_music);
            } else {
                String str = m5.f18663d;
                if (!TextUtils.isEmpty(str)) {
                    this.h1.setText(str);
                } else {
                    this.h1.setText(R.string.widget_music_not_playing);
                }
            }
        }
        TextViewCustomFont textViewCustomFont2 = this.f18712i1;
        if (textViewCustomFont2 != null) {
            if (!m5.f18660a) {
                textViewCustomFont2.setText(R.string.widget_music_enable_access_hint);
            } else {
                String str2 = m5.e;
                if (!TextUtils.isEmpty(str2)) {
                    this.f18712i1.setText(str2);
                } else if (m5.f18661b) {
                    this.f18712i1.setText(R.string.widget_music_unknown_artist);
                } else {
                    this.f18712i1.setText(R.string.widget_music_tap_to_play);
                }
            }
        }
        int i9 = 0;
        if (this.f18715n1 != null) {
            if (!m5.f18660a) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            AppCompatImageView appCompatImageView = this.f18713k1;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(i7);
            }
            AppCompatImageView appCompatImageView2 = this.f18714l1;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(i7);
            }
            AppCompatImageView appCompatImageView3 = this.m1;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(i7);
            }
            TextViewCustomFont textViewCustomFont3 = this.f18715n1;
            if (!m5.f18660a) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            textViewCustomFont3.setVisibility(i8);
        }
        AppCompatImageView appCompatImageView4 = this.f18714l1;
        if (appCompatImageView4 != null) {
            if (m5.f18664f) {
                i6 = R.drawable.ic_widget_pause;
            } else {
                i6 = R.drawable.ic_widget_play;
            }
            appCompatImageView4.setImageResource(i6);
        }
        ProgressBar progressBar = this.j1;
        if (progressBar != null) {
            if (!m5.f18660a) {
                i9 = 8;
            }
            progressBar.setVisibility(i9);
            this.j1.setProgressTintList(ColorStateList.valueOf(m5.f18668k));
            N0(m5);
        }
        if (this.f18711g1 != null) {
            Bitmap bitmap = m5.f18669l;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f18711g1.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.f18711g1.setImageBitmap(bitmap);
                this.f18711g1.setColorFilter((ColorFilter) null);
            } else {
                this.f18711g1.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                this.f18711g1.setImageResource(R.drawable.ic_widget_music_note);
                this.f18711g1.setColorFilter(m5.f18668k);
            }
        }
        M0();
    }

    public final void L0() {
        if (q0()) {
            RoundedImageView roundedImageView = this.f18711g1;
            if (roundedImageView != null) {
                roundedImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                this.f18711g1.setImageResource(R.drawable.ic_widget_music_note);
            }
            TextViewCustomFont textViewCustomFont = this.h1;
            if (textViewCustomFont != null) {
                textViewCustomFont.setText(R.string.widget_music);
            }
            TextViewCustomFont textViewCustomFont2 = this.f18712i1;
            if (textViewCustomFont2 != null) {
                textViewCustomFont2.setText(R.string.widget_music_tap_to_play);
            }
            ProgressBar progressBar = this.j1;
            if (progressBar != null) {
                progressBar.setVisibility(0);
                this.j1.setProgress(380);
            }
            AppCompatImageView appCompatImageView = this.f18713k1;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(0);
            }
            AppCompatImageView appCompatImageView2 = this.f18714l1;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(0);
            }
            AppCompatImageView appCompatImageView3 = this.m1;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(0);
            }
            TextViewCustomFont textViewCustomFont3 = this.f18715n1;
            if (textViewCustomFont3 != null) {
                textViewCustomFont3.setVisibility(8);
            }
            AppCompatImageView appCompatImageView4 = this.f18714l1;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setImageResource(R.drawable.ic_widget_play);
            }
        }
    }

    public final void M0() {
        com.google.android.gms.ads.internal.util.G g;
        Handler handler = this.f18708d1;
        if (handler != null && (g = this.f18709e1) != null && this.j1 != null) {
            M m5 = this.f18720s1;
            if (!q0() && isAttachedToWindow() && getWindowVisibility() == 0 && isShown() && m5 != null && m5.f18664f && m5.f18665h > 0) {
                if (!this.f18719r1) {
                    this.f18719r1 = true;
                    handler.postDelayed(g, 1000L);
                    return;
                }
                return;
            }
            this.f18719r1 = false;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        }
    }

    public final void N0(M m5) {
        long j6;
        ProgressBar progressBar = this.j1;
        if (progressBar == null) {
            return;
        }
        boolean z5 = m5.f18661b;
        if (z5) {
            long j7 = m5.f18665h;
            if (j7 > 0) {
                if (z5 && j7 > 0) {
                    boolean z6 = m5.f18664f;
                    j6 = m5.g;
                    if (z6) {
                        if (m5.f18666i > 0) {
                            j6 += Math.round(Math.max(0.0f, m5.f18667j) * ((float) Math.max(0L, SystemClock.elapsedRealtime() - r0)));
                        }
                    }
                    if (j6 < 0) {
                        j6 = 0;
                    }
                    if (j6 > j7) {
                        j6 = j7;
                    }
                } else {
                    j6 = 0;
                }
                this.j1.setProgress((int) Math.min(1000L, Math.max(0L, (j6 * 1000) / j7)));
                return;
            }
        }
        progressBar.setProgress(0);
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f18716o1 = z5;
        I0();
    }

    @Override // D3.d
    public View getGlassCardView() {
        return this.f18710f1;
    }

    @Override // D3.y
    public final void i0() {
        this.f18719r1 = false;
        Handler handler = this.f18708d1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        boolean o02 = o0();
        m0(Launcher.isUseLiquidGlass);
        boolean B5 = B();
        if (this.f18716o1 != o02 || this.f18717p1 != B5) {
            this.f18716o1 = o02;
            I0();
        }
        if (z5 && !q0()) {
            N g = N.g(getContext());
            if (g.h()) {
                g.f();
                g.m();
            }
        }
        if (B5) {
            b0();
        }
        M0();
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m0(Launcher.isUseLiquidGlass);
        F0();
        I0();
        if (q0()) {
            L0();
            return;
        }
        w0(this);
        if (!this.f18718q1) {
            N g = N.g(getContext());
            g.l(this, true);
            if (g.h()) {
                g.f();
                g.m();
            } else {
                K0(g.f18734m);
            }
            this.f18718q1 = true;
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18719r1 = false;
        Handler handler = this.f18708d1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        RoundedImageView roundedImageView = this.f18711g1;
        if (roundedImageView != null) {
            roundedImageView.setImageDrawable(null);
        }
        if (this.f18718q1) {
            N g = N.g(getContext());
            g.l(this, false);
            if (!g.h()) {
                MediaSessionManager mediaSessionManager = g.f18728f;
                if (mediaSessionManager != null && g.f18729h) {
                    try {
                        mediaSessionManager.removeOnActiveSessionsChangedListener(g.f18735n);
                    } catch (Throwable unused) {
                    }
                    g.f18729h = false;
                }
                MediaController mediaController = g.g;
                if (mediaController != null) {
                    try {
                        mediaController.unregisterCallback(g.f18736o);
                    } catch (Throwable unused2) {
                    }
                    g.g = null;
                }
                g.f18730i++;
                g.b();
            }
            this.f18718q1 = false;
        }
        D0(this);
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (B0(Launcher.isUseLiquidGlass, this.f18717p1)) {
            I0();
            G();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18706b1, i6, i7);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        Handler handler = this.f18708d1;
        if (handler != null) {
            if (i6 == 0) {
                M0();
                return;
            }
            this.f18719r1 = false;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18721t1 = onClickListener;
        super.setOnClickListener(this.f18722u1);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        super.setOnLongClickListener(onLongClickListener);
        View view = this.f18710f1;
        if (view != null && view != this) {
            if (onLongClickListener != null) {
                viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 6);
            } else {
                viewOnLongClickListenerC1598a = null;
            }
            view.setOnLongClickListener(viewOnLongClickListenerC1598a);
        }
    }
}
