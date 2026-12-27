package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.e4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0589e4 implements MA {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11980a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0589e4 f11957b = new C0589e4(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0589e4 f11958c = new C0589e4(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C0589e4 f11959d = new C0589e4(2);
    public static final C0589e4 e = new C0589e4(3);

    /* renamed from: f, reason: collision with root package name */
    public static final C0589e4 f11960f = new C0589e4(4);
    public static final C0589e4 g = new C0589e4(5);

    /* renamed from: h, reason: collision with root package name */
    public static final C0589e4 f11961h = new C0589e4(6);

    /* renamed from: i, reason: collision with root package name */
    public static final C0589e4 f11962i = new C0589e4(7);

    /* renamed from: j, reason: collision with root package name */
    public static final C0589e4 f11963j = new C0589e4(8);

    /* renamed from: k, reason: collision with root package name */
    public static final C0589e4 f11964k = new C0589e4(9);

    /* renamed from: l, reason: collision with root package name */
    public static final C0589e4 f11965l = new C0589e4(10);

    /* renamed from: m, reason: collision with root package name */
    public static final C0589e4 f11966m = new C0589e4(11);

    /* renamed from: n, reason: collision with root package name */
    public static final C0589e4 f11967n = new C0589e4(12);

    /* renamed from: o, reason: collision with root package name */
    public static final C0589e4 f11968o = new C0589e4(13);

    /* renamed from: p, reason: collision with root package name */
    public static final C0589e4 f11969p = new C0589e4(14);

    /* renamed from: q, reason: collision with root package name */
    public static final C0589e4 f11970q = new C0589e4(15);

    /* renamed from: r, reason: collision with root package name */
    public static final C0589e4 f11971r = new C0589e4(16);

    /* renamed from: s, reason: collision with root package name */
    public static final C0589e4 f11972s = new C0589e4(17);

    /* renamed from: t, reason: collision with root package name */
    public static final C0589e4 f11973t = new C0589e4(18);

    /* renamed from: u, reason: collision with root package name */
    public static final C0589e4 f11974u = new C0589e4(19);

    /* renamed from: v, reason: collision with root package name */
    public static final C0589e4 f11975v = new C0589e4(20);

    /* renamed from: w, reason: collision with root package name */
    public static final C0589e4 f11976w = new C0589e4(21);

    /* renamed from: x, reason: collision with root package name */
    public static final C0589e4 f11977x = new C0589e4(22);

    /* renamed from: y, reason: collision with root package name */
    public static final C0589e4 f11978y = new C0589e4(23);

    /* renamed from: z, reason: collision with root package name */
    public static final C0589e4 f11979z = new C0589e4(24);

    /* renamed from: A, reason: collision with root package name */
    public static final C0589e4 f11952A = new C0589e4(25);

    /* renamed from: B, reason: collision with root package name */
    public static final C0589e4 f11953B = new C0589e4(26);

    /* renamed from: C, reason: collision with root package name */
    public static final C0589e4 f11954C = new C0589e4(27);

    /* renamed from: D, reason: collision with root package name */
    public static final C0589e4 f11955D = new C0589e4(28);

    /* renamed from: E, reason: collision with root package name */
    public static final C0589e4 f11956E = new C0589e4(29);

    public /* synthetic */ C0589e4(int i6) {
        this.f11980a = i6;
    }

    @Override // com.google.android.gms.internal.ads.MA
    public final boolean b(int i6) {
        EnumC1117q6 enumC1117q6;
        EnumC1512z6 enumC1512z6;
        EnumC0462b7 enumC0462b7;
        switch (this.f11980a) {
            case 0:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 1:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 2:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        return true;
                    default:
                        return false;
                }
            case 3:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
            case 4:
                if (K.a(i6) != 0) {
                    return true;
                }
                return false;
            case 5:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 6:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 1000) {
                    return true;
                }
                return false;
            case 7:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) {
                    return true;
                }
                return false;
            case 8:
                switch (i6) {
                    case 0:
                        enumC1117q6 = EnumC1117q6.AD_INITIATER_UNSPECIFIED;
                        break;
                    case 1:
                        enumC1117q6 = EnumC1117q6.BANNER;
                        break;
                    case 2:
                        enumC1117q6 = EnumC1117q6.DFP_BANNER;
                        break;
                    case 3:
                        enumC1117q6 = EnumC1117q6.INTERSTITIAL;
                        break;
                    case 4:
                        enumC1117q6 = EnumC1117q6.DFP_INTERSTITIAL;
                        break;
                    case 5:
                        enumC1117q6 = EnumC1117q6.NATIVE_EXPRESS;
                        break;
                    case 6:
                        enumC1117q6 = EnumC1117q6.AD_LOADER;
                        break;
                    case 7:
                        enumC1117q6 = EnumC1117q6.REWARD_BASED_VIDEO_AD;
                        break;
                    case 8:
                        enumC1117q6 = EnumC1117q6.BANNER_SEARCH_ADS;
                        break;
                    case 9:
                        enumC1117q6 = EnumC1117q6.GOOGLE_MOBILE_ADS_SDK_ADAPTER;
                        break;
                    case 10:
                        enumC1117q6 = EnumC1117q6.APP_OPEN;
                        break;
                    case 11:
                        enumC1117q6 = EnumC1117q6.REWARDED_INTERSTITIAL;
                        break;
                    default:
                        enumC1117q6 = null;
                        break;
                }
                if (enumC1117q6 != null) {
                    return true;
                }
                return false;
            case 9:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 4) {
                    return true;
                }
                return false;
            case 10:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 11:
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 4) {
                                    if (i6 != 5) {
                                        enumC1512z6 = null;
                                    } else {
                                        enumC1512z6 = EnumC1512z6.SUSPENDED;
                                    }
                                } else {
                                    enumC1512z6 = EnumC1512z6.DISCONNECTED;
                                }
                            } else {
                                enumC1512z6 = EnumC1512z6.DISCONNECTING;
                            }
                        } else {
                            enumC1512z6 = EnumC1512z6.CONNECTED;
                        }
                    } else {
                        enumC1512z6 = EnumC1512z6.CONNECTING;
                    }
                } else {
                    enumC1512z6 = EnumC1512z6.UNSPECIFIED;
                }
                if (enumC1512z6 != null) {
                    return true;
                }
                return false;
            case 12:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) {
                    return true;
                }
                return false;
            case 13:
                if (i6 == 0 || i6 == 1) {
                    return true;
                }
                return false;
            case 14:
                switch (i6) {
                    case 0:
                        enumC0462b7 = EnumC0462b7.AD_FORMAT_TYPE_UNSPECIFIED;
                        break;
                    case 1:
                        enumC0462b7 = EnumC0462b7.BANNER;
                        break;
                    case 2:
                        enumC0462b7 = EnumC0462b7.INTERSTITIAL;
                        break;
                    case 3:
                        enumC0462b7 = EnumC0462b7.NATIVE_EXPRESS;
                        break;
                    case 4:
                        enumC0462b7 = EnumC0462b7.NATIVE_CONTENT;
                        break;
                    case 5:
                        enumC0462b7 = EnumC0462b7.NATIVE_APP_INSTALL;
                        break;
                    case 6:
                        enumC0462b7 = EnumC0462b7.NATIVE_CUSTOM_TEMPLATE;
                        break;
                    case 7:
                        enumC0462b7 = EnumC0462b7.DFP_BANNER;
                        break;
                    case 8:
                        enumC0462b7 = EnumC0462b7.DFP_INTERSTITIAL;
                        break;
                    case 9:
                        enumC0462b7 = EnumC0462b7.REWARD_BASED_VIDEO_AD;
                        break;
                    case 10:
                        enumC0462b7 = EnumC0462b7.BANNER_SEARCH_ADS;
                        break;
                    default:
                        enumC0462b7 = null;
                        break;
                }
                if (enumC0462b7 != null) {
                    return true;
                }
                return false;
            case 15:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 16:
                if (i6 == 0 || i6 == 1 || i6 == 1000) {
                    return true;
                }
                return false;
            case 17:
                if (i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 18:
                if (i6 == 0 || i6 == 1) {
                    return true;
                }
                return false;
            case 19:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 1999) {
                    return true;
                }
                switch (i6) {
                    case 1000:
                    case 1001:
                    case 1002:
                    case 1003:
                    case 1004:
                    case 1005:
                    case 1006:
                    case 1007:
                    case 1008:
                    case 1009:
                    case 1010:
                        return true;
                    default:
                        return false;
                }
            case 20:
                if (i6 == 0 || i6 == 1) {
                    return true;
                }
                return false;
            case C0898l7.zzm /* 21 */:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) {
                    return true;
                }
                return false;
            case 22:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) {
                    return true;
                }
                return false;
            case 23:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) {
                    return true;
                }
                return false;
            case 24:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        return true;
                    default:
                        return false;
                }
            case 25:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return true;
                    default:
                        return false;
                }
            case 26:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) {
                    return true;
                }
                return false;
            case 27:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
            case 28:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        return true;
                    default:
                        return false;
                }
            default:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) {
                    return true;
                }
                return false;
        }
    }
}
