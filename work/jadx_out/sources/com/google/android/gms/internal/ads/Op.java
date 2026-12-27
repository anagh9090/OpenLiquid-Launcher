package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import y1.C2249a;

/* loaded from: classes.dex */
public final class Op implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9644a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9645b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9646c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f9647d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public final Wv f9648f;

    public Op(C0515ca c0515ca, Context context, ScheduledExecutorService scheduledExecutorService, Wv wv, int i6, boolean z5, boolean z6) {
        this.e = context;
        this.f9647d = scheduledExecutorService;
        this.f9648f = wv;
        this.f9645b = z5;
        this.f9646c = z6;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f9644a) {
            case 0:
                return 40;
            default:
                return 50;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f9644a) {
            case 0:
                C1161r7 c1161r7 = AbstractC1293u7.f14473L0;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    C0264Cd c0264Cd = new C0264Cd();
                    E1.f fVar = C0035p.f435f.f436a;
                    T1.f fVar2 = T1.f.f3189b;
                    Context context = (Context) this.e;
                    int c6 = fVar2.c(context, 12451000);
                    if (c6 == 0 || c6 == 2) {
                        AbstractC0257Bd.f7309a.execute(new Rv(12, context, c0264Cd));
                    }
                    Ov r5 = Ov.r(c0264Cd);
                    final int i6 = 0;
                    InterfaceC1542zt interfaceC1542zt = new InterfaceC1542zt(this) { // from class: com.google.android.gms.internal.ads.Np

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ Op f9501b;

                        {
                            this.f9501b = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
                        
                            if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14474L2)).booleanValue() == false) goto L14;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
                        
                            r2 = com.google.android.gms.internal.ads.C0491bt.f((android.content.Context) r0.e);
                            java.util.Objects.requireNonNull(r9);
                            r3 = r9.f25115a;
                            java.util.Objects.requireNonNull(r3);
                            r4 = ((android.content.Context) r0.e).getPackageName();
                            r5 = ((java.lang.Long) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14508R2)).longValue();
                            r7 = r0.f9646c;
                            r2.getClass();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:16:0x0098, code lost:
                        
                            monitor-enter(com.google.android.gms.internal.ads.C0491bt.class);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
                        
                            r0 = r2.a(r3, r4, r5, r7);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:19:0x009d, code lost:
                        
                            monitor-exit(com.google.android.gms.internal.ads.C0491bt.class);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
                        
                            r1 = r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
                        
                            A1.r.f67A.g.i("AdIdInfoSignalSource.getPaidV1", r0);
                            r1 = new A1.e(6);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
                        
                            if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14480M2)).booleanValue() != false) goto L34;
                         */
                        @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object a(Object obj) {
                            String string;
                            switch (i6) {
                                case 0:
                                    Op op = this.f9501b;
                                    C2249a c2249a = (C2249a) obj;
                                    op.getClass();
                                    A1.e eVar = new A1.e(6);
                                    if (!op.f9645b) {
                                        break;
                                    }
                                    if (op.f9645b) {
                                        break;
                                    }
                                    return new Mo(c2249a, null, eVar, 2);
                                default:
                                    Op op2 = this.f9501b;
                                    op2.getClass();
                                    E1.f fVar3 = C0035p.f435f.f436a;
                                    ContentResolver contentResolver = ((Context) op2.e).getContentResolver();
                                    if (contentResolver == null) {
                                        string = null;
                                    } else {
                                        string = Settings.Secure.getString(contentResolver, "android_id");
                                    }
                                    return new Mo(null, string, new A1.e(6), 2);
                            }
                        }
                    };
                    Wv wv = this.f9648f;
                    C1544zv X5 = At.X(r5, interfaceC1542zt, wv);
                    final int i7 = 1;
                    return At.I((Ov) At.a0(X5, ((Long) rVar.f444c.a(AbstractC1293u7.f14478M0)).longValue(), TimeUnit.MILLISECONDS, this.f9647d), Throwable.class, new InterfaceC1542zt(this) { // from class: com.google.android.gms.internal.ads.Np

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ Op f9501b;

                        {
                            this.f9501b = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
                        
                            if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14474L2)).booleanValue() == false) goto L14;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
                        
                            r2 = com.google.android.gms.internal.ads.C0491bt.f((android.content.Context) r0.e);
                            java.util.Objects.requireNonNull(r9);
                            r3 = r9.f25115a;
                            java.util.Objects.requireNonNull(r3);
                            r4 = ((android.content.Context) r0.e).getPackageName();
                            r5 = ((java.lang.Long) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14508R2)).longValue();
                            r7 = r0.f9646c;
                            r2.getClass();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:16:0x0098, code lost:
                        
                            monitor-enter(com.google.android.gms.internal.ads.C0491bt.class);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:18:0x0099, code lost:
                        
                            r0 = r2.a(r3, r4, r5, r7);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:19:0x009d, code lost:
                        
                            monitor-exit(com.google.android.gms.internal.ads.C0491bt.class);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
                        
                            r1 = r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
                        
                            A1.r.f67A.g.i("AdIdInfoSignalSource.getPaidV1", r0);
                            r1 = new A1.e(6);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
                        
                            if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14480M2)).booleanValue() != false) goto L34;
                         */
                        @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object a(Object obj) {
                            String string;
                            switch (i7) {
                                case 0:
                                    Op op = this.f9501b;
                                    C2249a c2249a = (C2249a) obj;
                                    op.getClass();
                                    A1.e eVar = new A1.e(6);
                                    if (!op.f9645b) {
                                        break;
                                    }
                                    if (op.f9645b) {
                                        break;
                                    }
                                    return new Mo(c2249a, null, eVar, 2);
                                default:
                                    Op op2 = this.f9501b;
                                    op2.getClass();
                                    E1.f fVar3 = C0035p.f435f.f436a;
                                    ContentResolver contentResolver = ((Context) op2.e).getContentResolver();
                                    if (contentResolver == null) {
                                        string = null;
                                    } else {
                                        string = Settings.Secure.getString(contentResolver, "android_id");
                                    }
                                    return new Mo(null, string, new A1.e(6), 2);
                            }
                        }
                    }, wv);
                }
                return At.N(new Exception("Did not ad Ad ID into query param."));
            default:
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.u6)).booleanValue() && this.f9646c) {
                    return Tv.f10353l;
                }
                if (!this.f9645b) {
                    return Tv.f10353l;
                }
                Tv tv = Tv.f10353l;
                C1375w1 c1375w1 = new C1375w1(17);
                C0250Ad c0250Ad = (C0250Ad) this.f9648f;
                return At.I(At.a0(At.X(tv, c1375w1, c0250Ad), ((Long) AbstractC0811j8.f12604a.t()).longValue(), TimeUnit.MILLISECONDS, this.f9647d), Exception.class, new C0822jc(8, this), c0250Ad);
        }
    }

    public Op(C1394wd c1394wd, boolean z5, boolean z6, C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService) {
        this.e = c1394wd;
        this.f9645b = z5;
        this.f9646c = z6;
        this.f9648f = c0250Ad;
        this.f9647d = scheduledExecutorService;
    }
}
