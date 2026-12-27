package a1;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import s1.m;

/* renamed from: a1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0161k {

    /* renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f4598d;
    public static final Bitmap.Config[] e;

    /* renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f4599f;
    public static final Bitmap.Config[] g;

    /* renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f4600h;

    /* renamed from: a, reason: collision with root package name */
    public final C0155e f4601a = new C0155e(1);

    /* renamed from: b, reason: collision with root package name */
    public final g2.g f4602b = new g2.g(12);

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f4603c = new HashMap();

    static {
        Bitmap.Config config;
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            int length = configArr.length - 1;
            config = Bitmap.Config.RGBA_F16;
            configArr[length] = config;
        }
        f4598d = configArr;
        e = configArr;
        f4599f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f4600h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i6, Bitmap.Config config) {
        return "[" + i6 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap d6 = d(bitmap.getConfig());
        Integer num2 = (Integer) d6.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                d6.remove(num);
                return;
            } else {
                d6.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(m.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7 A[EDGE_INSN: B:34:0x00a7->B:20:0x00a7 BREAK  A[LOOP:0: B:10:0x0059->B:32:0x00a5], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap b(int i6, int i7, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int length;
        Bitmap bitmap;
        Bitmap.Config config2;
        int i8 = 0;
        int d6 = m.d(config) * i6 * i7;
        C0155e c0155e = this.f4601a;
        InterfaceC0158h interfaceC0158h = (InterfaceC0158h) ((ArrayDeque) c0155e.f811k).poll();
        if (interfaceC0158h == null) {
            interfaceC0158h = c0155e.f();
        }
        C0160j c0160j = (C0160j) interfaceC0158h;
        c0160j.f4596b = d6;
        c0160j.f4597c = config;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.RGBA_F16;
            if (config2.equals(config)) {
                configArr = e;
                length = configArr.length;
                while (true) {
                    if (i8 < length) {
                        break;
                    }
                    Bitmap.Config config3 = configArr[i8];
                    Integer num = (Integer) d(config3).ceilingKey(Integer.valueOf(d6));
                    if (num != null && num.intValue() <= d6 * 8) {
                        if (num.intValue() != d6 || (config3 != null ? !config3.equals(config) : config != null)) {
                            c0155e.c(c0160j);
                            int intValue = num.intValue();
                            Object obj = (InterfaceC0158h) ((ArrayDeque) c0155e.f811k).poll();
                            if (obj == null) {
                                obj = c0155e.f();
                            }
                            c0160j = (C0160j) obj;
                            c0160j.f4596b = intValue;
                            c0160j.f4597c = config3;
                        }
                    } else {
                        i8++;
                    }
                }
                bitmap = (Bitmap) this.f4602b.D(c0160j);
                if (bitmap != null) {
                    a(Integer.valueOf(c0160j.f4596b), bitmap);
                    bitmap.reconfigure(i6, i7, config);
                }
                return bitmap;
            }
        }
        int i9 = AbstractC0159i.f4594a[config.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        configArr = new Bitmap.Config[]{config};
                    } else {
                        configArr = f4600h;
                    }
                } else {
                    configArr = g;
                }
            } else {
                configArr = f4599f;
            }
        } else {
            configArr = f4598d;
        }
        length = configArr.length;
        while (true) {
            if (i8 < length) {
            }
            i8++;
        }
        bitmap = (Bitmap) this.f4602b.D(c0160j);
        if (bitmap != null) {
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap hashMap = this.f4603c;
        NavigableMap navigableMap = (NavigableMap) hashMap.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            hashMap.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    public final void e(Bitmap bitmap) {
        int c6 = m.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        C0155e c0155e = this.f4601a;
        InterfaceC0158h interfaceC0158h = (InterfaceC0158h) ((ArrayDeque) c0155e.f811k).poll();
        if (interfaceC0158h == null) {
            interfaceC0158h = c0155e.f();
        }
        C0160j c0160j = (C0160j) interfaceC0158h;
        c0160j.f4596b = c6;
        c0160j.f4597c = config;
        this.f4602b.S(c0160j, bitmap);
        NavigableMap d6 = d(bitmap.getConfig());
        Integer num = (Integer) d6.get(Integer.valueOf(c0160j.f4596b));
        Integer valueOf = Integer.valueOf(c0160j.f4596b);
        int i6 = 1;
        if (num != null) {
            i6 = 1 + num.intValue();
        }
        d6.put(valueOf, Integer.valueOf(i6));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f4602b);
        sb.append(", sortedSizes=(");
        HashMap hashMap = this.f4603c;
        for (Map.Entry entry : hashMap.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!hashMap.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
