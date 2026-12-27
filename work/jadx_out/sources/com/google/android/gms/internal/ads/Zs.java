package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class Zs {
    public static final String g = new UUID(0, 0).toString();

    /* renamed from: a, reason: collision with root package name */
    public final String f11259a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11260b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11261c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11262d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final C0620es f11263f;

    public Zs(Context context, String str, String str2, String str3) {
        if (C0620es.f12060m == null) {
            C0620es.f12060m = new C0620es(context, 1);
        }
        this.f11263f = C0620es.f12060m;
        this.f11259a = str;
        this.f11260b = str.concat("_3p");
        this.f11261c = str2;
        this.f11262d = str2.concat("_3p");
        this.e = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final A1.e a(String str, String str2, long j6, boolean z5) {
        boolean z6;
        long currentTimeMillis;
        String str3;
        String str4;
        String str5 = this.f11260b;
        C0620es c0620es = this.f11263f;
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(g)) {
                    String string = ((SharedPreferences) c0620es.f12062l).getString(str5, null);
                    String string2 = ((SharedPreferences) c0620es.f12062l).getString("paid_3p_hash_key", null);
                    if (string != null && string2 != null) {
                        if (!string.equals(e(str, str2, string2))) {
                            return b(str, str2);
                        }
                        if (str == null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis < 0) {
                            String str6 = this.f11261c;
                            String str7 = this.f11262d;
                            if (z6) {
                                str3 = str7;
                            } else {
                                str3 = str6;
                            }
                            long j7 = ((SharedPreferences) c0620es.f12062l).getLong(str3, -1L);
                            if (j7 != -1) {
                                if (currentTimeMillis < j7) {
                                    if (z6) {
                                        str4 = str7;
                                    } else {
                                        str4 = str6;
                                    }
                                    c0620es.c(Long.valueOf(currentTimeMillis), str4);
                                } else if (currentTimeMillis >= j7 + j6) {
                                    return b(str, str2);
                                }
                            }
                            if (!z6) {
                                str5 = this.f11259a;
                            }
                            String string3 = ((SharedPreferences) c0620es.f12062l).getString(str5, null);
                            if (string3 == null && !z5) {
                                return b(str, str2);
                            }
                            if (z6) {
                                str6 = str7;
                            }
                            return new A1.e(string3, ((SharedPreferences) c0620es.f12062l).getLong(str6, -1L), 6);
                        }
                        throw new IllegalStateException(this.e.concat(": Invalid negative current timestamp. Updating PAID failed"));
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new A1.e(6);
        }
        if (str == null) {
        }
        currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < 0) {
        }
    }

    public final A1.e b(String str, String str2) {
        if (str == null) {
            return c(UUID.randomUUID().toString(), false);
        }
        String uuid = UUID.randomUUID().toString();
        this.f11263f.c(uuid, "paid_3p_hash_key");
        return c(e(str, str2, uuid), true);
    }

    public final A1.e c(String str, boolean z5) {
        String str2;
        String str3;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis >= 0) {
            if (z5) {
                str2 = this.f11262d;
            } else {
                str2 = this.f11261c;
            }
            Long valueOf = Long.valueOf(currentTimeMillis);
            C0620es c0620es = this.f11263f;
            c0620es.c(valueOf, str2);
            if (z5) {
                str3 = this.f11260b;
            } else {
                str3 = this.f11259a;
            }
            c0620es.c(str, str3);
            return new A1.e(str, currentTimeMillis, 6);
        }
        throw new IllegalStateException(this.e.concat(": Invalid negative current timestamp. Updating PAID failed"));
    }

    public final void d(boolean z5) {
        String str;
        String str2;
        if (z5) {
            str = this.f11262d;
        } else {
            str = this.f11261c;
        }
        C0620es c0620es = this.f11263f;
        c0620es.e(str);
        if (z5) {
            str2 = this.f11260b;
        } else {
            str2 = this.f11259a;
        }
        c0620es.e(str2);
    }

    public final String e(String str, String str2, String str3) {
        String str4;
        if (str2 != null && str3 != null) {
            return UUID.nameUUIDFromBytes(Up.o(str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append(": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        String str5 = "not null";
        if (str2 != null) {
            str4 = "not null";
        } else {
            str4 = "null";
        }
        sb.append(str4);
        sb.append(", hashKey is ");
        if (str3 == null) {
            str5 = "null";
        }
        sb.append(str5);
        throw new IllegalArgumentException(sb.toString());
    }
}
