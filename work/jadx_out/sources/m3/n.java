package m3;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.InflaterInputStream;
import k0.AbstractC1854a;
import w3.a0;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f22904a = {254, 173, 182, 287, 279, 296, 189, 265, 269, 317, 250, 243, 239, 264, 362, 279, 291, 267, 275, 328, 366, 288, 379, 326, 359, 375, 387, 345, 375, 422, 430, 278, 288, 285};

    /* renamed from: b, reason: collision with root package name */
    public static volatile String f22905b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile String f22906c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile String f22907d;
    public static volatile String e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f22908f;
    public static volatile String g;

    /* renamed from: h, reason: collision with root package name */
    public static volatile String f22909h;

    /* renamed from: i, reason: collision with root package name */
    public static AlertDialog f22910i;

    public static float a(float f6, float f7, float f8) {
        return Math.max(f7, Math.min(f8, f6));
    }

    public static float b(float f6) {
        return Math.max(0.0f, Math.min(1.0f, f6));
    }

    public static float c(float f6, float f7, float f8, float f9, float f10) {
        return a(f6 / Math.max(0.05f, (f7 + f8) * 0.5f), 0.0f, Math.min(f9, f10) * 0.5f);
    }

    public static float d(float f6, float f7, float f8, float f9) {
        return Math.max(0.5f, (((1.0f - Math.min(1.0f, Math.max(0.05f, (f7 + f8) * 0.5f))) * (f9 - 1.0f)) + 1.0f) * f6);
    }

    public static m e(int i6) {
        if (i6 == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                i6 = 1;
            } else {
                i6 = 2;
            }
        }
        if (i6 == 1 && Build.VERSION.SDK_INT >= 33) {
            return new C1954b();
        }
        return new y();
    }

    public static String f(String str) {
        try {
            byte[] decode = Base64.decode(str, 0);
            byte[] bArr = new byte[34];
            for (int i6 = 0; i6 < 34; i6++) {
                bArr[i6] = (byte) (((((i6 * 3) + 165) & 255) ^ (f22904a[i6] - ((i6 * 7) + 13))) & 255);
            }
            byte[] bArr2 = new byte[decode.length];
            for (int i7 = 0; i7 < decode.length; i7++) {
                bArr2[i7] = (byte) (decode[i7] ^ bArr[i7 % 34]);
            }
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr2));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr3 = new byte[1024];
            while (true) {
                int read = inflaterInputStream.read(bArr3);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr3, 0, read);
                } else {
                    inflaterInputStream.close();
                    return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                }
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    public static Activity g(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return g(((ContextWrapper) context).getBaseContext());
    }

    public static String h() {
        if (f22908f == null) {
            synchronized (n.class) {
                try {
                    if (f22908f == null) {
                        f22908f = f("LOtdw5BCs0F5totjAuMv+ngePfufQ3zOHmhoWZ169uKX0Inc9szHpJQor087IJ4Ibk6rQZVuXwHSSEfsv+qWhsZHAYF/UQqAB2o8B8+xegSEjhRUE+9mF/Fti2sVU+I0Sa9SHnTjl1DpQWzLRUCkYkLyQSrw2vcTN8yE7nNxrk04VMaOZ52JXd8mq4w6Qx/GyNsr36By9IAs+ZSZcjR74B1n31FtcEKYl+JXJSLXBYUcl49iJoL2Nyb2zj/wsCutZhms");
                    }
                } finally {
                }
            }
        }
        return f22908f;
    }

    public static String i() {
        if (f22907d == null) {
            synchronized (n.class) {
                try {
                    if (f22907d == null) {
                        f22907d = f("LOtt3B4C8kFldJNmgkCpIV+YWoUW5jZu/1kE4XkEvUJaxYwkOCIoap/qNQbSY7STz6yiUYmRJcIghJUI1BUPBIR3+lI5LTZarlWKhquK69yR/46uRE9cD9FpTceaQr4XP/bxgNrMyMJNqsJ76xENQKImP9CSAgYZkPo4il3RlUAhNUOjHI89TRVBzyWDgurrfB9P5pxmitxtew4KGwGqz2oHK7EUVcQq4l5UXZCx6sxKyeVjtFlDoWKzYnimIu5gWvkeSIgHxhEMo2yp3s+IuZmtopQin9xHb9h4wEzTaoKTlLlohR+XIINZa65znpTtvqQ=");
                    }
                } finally {
                }
            }
        }
        return f22907d;
    }

    public static String j() {
        if (e == null) {
            synchronized (n.class) {
                try {
                    if (e == null) {
                        e = f("LOu1BQYj0kdlT5PwJzMi0V/0xRQQuV/Jt/F2wh/pNWCWXPIUakV1BzhUsn9ypqhXB083hh2VpLQRFeHyvAQCXCqHVcwC1WLi8+UKKAJGx+L+s2D+m7k/l68IRWUx3vu2MI0MRlP3yu7PDUmXO49b8Rsm1cYmvAT8/sACF4VhOlbjIlUYBRjRfhPHI4fMBtdayVdbtSBa5Wm1GNNYsAbuKEWzKnWnipMYKNSv+/HTFnE9uhDk7QDGKtfMh3vFykm4pFj0rw5ovuE7KS0fE6LrDAbvW9hL5isXeeGTBNAqgDyYyGSGX9xyiEct6X3O6YqMM1a8K8x0P6Z/SR8+32HVDbOir2or0b1am39t+Cpu7euiYEWSEVAy5DO4+JP+GTUw6l9CEp69lPEMbBdEZ66xtdjSVG+77QmskK9Q53UfPSxSQ5Ap6WymQI3vegCPf5llaYfEirJ2LQI76DQLFXEjtoYIarvs9NTFdJGfuY4OOLdhgGZGTQRuKBB+VxARN7sIH5CvSkXtny5tOBjCOooLAlPW1kYuWpmejhm63qPXRfWZXZcX+P5+GIp7eBBFpnJ4RwQxdARaOxEIU5/nRvmmA896+XW9CE90IMHnrx4W6PMIRog5Yz97qhCsOi+DIndhWd6qdEL3DlLqzfyLbt7RoY6CBee3HX6sdxgaWDWQKCNlw8bGEPzezCrHMx84wlmJQtb6pFIbzWXySmj7Encx/PCYhSWZmpPkgvS+qJRsMB89vYp8NsLiOgdDKbb55DzpH0P1bHBitD1GlEQBOxlkqzSLT409Hiz4kUlX8vZzpAa7SBOkK/5dFfngHPoPVKbHQZRBoQPTXDrG5V3peI5fZo8JtCQsFTxgF9Y5prRzJy31/tRjDqzaNXGTp1beH78otxBlMzxV/D1wsJEtkbhPp0yKD8Upl/1Xz3latS2oO2MNnG2jk3PJs6DGzqAZgnZ7u4mtkJuafltedMXVzfV/b16uj/illbp2z6bjESxnJE9I/NAhfP7+eeGXtFVpGYTcYMOiYFioQqsyDuTOM0y9hIhIRk8dphDIgmp1yz3BYKM5T672KFftpUc70cecfzXlE7AEe3HYyuHqPtkmd+GT7LQmilbIRwAybrO2T34qqE7WhqUF4rB0vhBY+TV6dIzfirFAsSq+3H1gXYa0Rs4I4ZOIhAdIfEr6gMAPI+74KgWY+XJACZBP79njuQjJbOJP2owfYZ5rDvgYXaLICcF6BZYzHcOvkFy6CEHJWf4n5Gh2XwsKOsmS5NjN5DNkfWHmhmFbGb1U+THkoSk0jbJQWD9R7FczwLMacX66z7JIDqUTMasGD19ZT0kv4ZJlSh+P0X2rW7M01/uSdewSyj6/nNH9W6ennXunoI1w3TiuW/cS8+weIMnqPnz9Njx2KG+FN717R6u/hrTd6nrxafsCHWKe5OTu/1+kaQ4PYLFALPeS4Rz3WGOOhAPBAyazy4Tsh34lgTDTJEpJ7WrZU1ySumU/IgkCs4kz3sZvLh/vyEAjsN7Xj24qP83ikdnSLzsFDHI91OvwXDpkbGYfnUpyG4mo/DChzC3QSASW7LB+5M7GQagZreo08mB0hAlHCMbJYnlHIm4=");
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public static String k() {
        if (f22906c == null) {
            synchronized (n.class) {
                try {
                    if (f22906c == null) {
                        f22906c = f("LOu1BQQj2jVlT6vwHzK6H7Ru4htdxTRiUkOj+RV3stWDnCWd04uWllija8TbbHQXxUk6ytQA17mqHbHccCTxKYlX26ezc4L/9ndgBnqS5+EYOzmclbOj81zSZBx6hBwWwERtq4O2o46nlvnO7kgJ82rQe5emuBWo5zaDhrmK+FwSUqHIAOjGS2lWaw2J0te873eCoZD9zXeG2keRPsvqfbXSfu1a4zkSAgAbanNQIPEw7hqY7uI9M21rQ+bUCY3MCYx0mxuF6Kz0YoLaFxiDGWNfIE/IgNW59FiNiuRq4X7G68l3luzijT6mBn/z6y50PyO2WcqZsU+gGLGFJ1tr4vlHZN5vQZDbKe5vqzBl6FWUKSYo/1b5WR5BCXSd0djPXmAqWj0HAuukjTZ1OjB00p5Hyr9mzt+4wZCBLRDIQJxuh8ZbXJ0aVb1yjWgB+kbF4xem5YXMHA29eQHP/ptxAFJT3vtRHHa4NWcJkRH1JYZPA5R7raaeCKhpc1ke0/em8ihApQ+Str+VWfdTfMFabbDazF3o6HgXC/VPkxfYTFs2AWfJV9I6pwDmFt8sajk/09pBHadCDYMSQnSIa6sinoQNzpqgfCjpeZOCOt4IhPEK7XYep+0wejM6iIvARPXoCh8E4+WZ3Hy2rh/c5D4/xDo/nUGaOXbLF3FMr3dJxglp0XCj0zT3H9kUVY+rajheu9F8Ofx8H4t4CGupco4iO106cL6GmOb4HrtYvY0F52vftyLf0a3gLQVo+HmnTJgwVRBExE13WmRi4rmIgbFSj3D33L+n2pwzCbLWzGweYnPrqKaM/sKthsQ1cV5la8SO5+eopvEROhpIFXH0EacPy94gCwZJCFMONm3a1PFitYHCkwZ+LJRVF7wnoano1LZ9vMNLJnlSeU4SuaCHuZ5Veb/G8GOcQ3w8X2/+4L95iy3hpFjMYmFvneCE0QNeuwYPxwfTTqY132Efef1Si9jbYyQPUphJOUw8k5mNv4F5wvCpdNhHa1ua2fGYbk//61Lu395Pj0WhYH6GOE4Fww6Ra8L/tMupomX3Hjk9RDDWIRzsOtQnIw23mZCXFM/s/v1Xo574UxqvJrt7XgSollM72eVBjvg7/ZJXp9oHRbY/rkP5svZKRII7e8qozt8uAh5/rNHMiTIuCzVQu5HR7vSJAMqsby+HMBUmdguTGHpMX/k/+YAsIm+pQUYArDP+zn6J6wvNYEi1iO7iQ2tHfNmWNIG440PSlRDc3i13Ofw6qlOZmmMtXROesDKqoP3aJUXORVRk/WsRjY5oMSvN/mVKTfNNS3WKQ30EbdL4nbtsjg8xR1QX50FtowxNT+IJrp4ttqxKu9SZ24RvyxcfGZ+PyhFJ4v/zrW1Dx35CE33/C0Rc5vxlpZ1HDikX9gPz+RUyRmhT0FqkPnhhxbjc13YJJG9SzckF+uCBoEIo75Q9hn6TidGT7pwschDJXtV/u1WSUVy9tcMawAPuTAiyLQPsrv5MtIDVJJZgLx87DjPkSssd9I78aPcGCTSWjcVKvt3iqioMaT6HP4RS4OW6ONeSoTVlRxAkRr98vPvGyZu0k3Ni2A==");
                    }
                } finally {
                }
            }
        }
        return f22906c;
    }

    public static String l() {
        if (f22909h == null) {
            synchronized (n.class) {
                try {
                    if (f22909h == null) {
                        f22909h = f("LOvlBYAj00llT4Pw99gbestO981p7dg7cqaF7CmJF9p82gIo0hMrbVDs8ZIzqjjTrcKQZ1ccmxM8yf69BKajrMGVEq8w/S7t4TKorElN3yA5FckQBWAu8gsZTAwiN0kBs1+lbhBkxlZczvOaamfSiEx4+iMGXtcs6vllNl7utGd5m4F8mIUSeuWsbNUze6QoXKTo+T7Clrqyuv5A0Ovu1ggueuX0Pxv2ULoeJO7itQnfuj/4gtFjxnPitay3h/qdYMTEZKbtBsmiHlX0YGapB2xN12fo+mN65X9js0nM4nr/du8Py1u4y9xbMAWtnZ6LsGjmYeaGBB3zGKn+Vkgs1eeDE4x5I4B4r/DrEXhDHnSqVmuh3RnuBieUhjLdy43ph2vv4FIEaVb8UiuYzrQV1LXymwT23zTokzGN3llchdRlmatqQOP2RwLtwnq83b81Mg8VxxuF7BWz6xFxav7Fv4QM3MBN3JwNDMpeufT5e1tWwmRUnVO5kACRGdvwYY2kLdIBS61yHM2fU9Rrxa6ioP5e2qGuoGZozWQEY3vf7/bDR2F1oZPVezIDtdc0eNZXWsxg/Xm/wYiKFIkl9MBTJpHhsB4hXVl9FIQDZxFjAEl5jFvqke2EZCjtbECIiqq9/Fk37kkTHWHlSOUcuANGuq4g37F/V8AGlGSjmxR4MUQsqM+ljCae1+nkmwbFWuAmQenLNCZEaqXXOPw9dmPrOzxVG6hyDV82e17pTqwAFRFK0B8tIvWaSyL8o0LG8OUAs+CyUJhVavJOBc+RUNkTq8hxGIlnGiZXUxXg+GIJajQn2S282Tp/+KKMOLxlmjGgMeGBdyoghBQ/fItdPUBx3MGd0a9hrg6fnWcclWvTOAgDNfLcqmvpX510vymGJEQquWzwYybBCSt7MEpmRcsZAGC38DDAf+c/E3ujUf7qsYH+pBs54GjDHyYxxOtxHtl4GaqzRCtbEqFVZ8YJSKHDXvTpY2TkznmpCoZL2qH/mVQdtO5tr1EEAj/WcR9ERSyY/MXeySCyDW+ho+Vws4yQbojg3/YKyDvnCuyihnRJCJbaSl1MQ1ca8WxJHp9+WPAyNQJobkmVI517E0hVUK7pTA84Eb0aap0ppFgbYiqfyT+MSs3SWp5ye24m7D/O0fLgSp/DRyd7dN9JOtdRT6rt3ANx2cuJ5SbinD7pu9DpKtCwcSRLPgk0z0p9266Hn3cJERTifvLLJ5E3FiuW06hEusV9chfvB7eATa073kvBfAQKQ6wxyxpvvVbsypL9cSoZWxnqfks6SJK9W4DPGv5Tn46/wgZDfGQjPaQvMPtIR7YFFXP9vGJNAfAQwts0nWPnDjFY+g2BvnGCK+XYFqs3W6E/1Rj24NJhfFCRrcxVCCe8YKljQCT7rvANUO5OLdI/s9judZw6yZEztPAIu+AnZPQfCARw/nrkauJKeRJi0IQtUqlOZTzusGNsvvM+ogHzvo/mDO75wpURslmxEohtUYeBKdTRy3DDJXmT4B6YWn6L0DKdCI4yre43HwSWSlfCKIJVfxAxD+H/DIpnkssn6vUma8xb7vnZ+d/SkUCbOv1L");
                    }
                } finally {
                }
            }
        }
        return f22909h;
    }

    public static String m() {
        if (g == null) {
            synchronized (n.class) {
                try {
                    if (g == null) {
                        g = f("LOtd3JJCs0FltYsizVEeVbdHbnkbljPoR1kO4FU3BnB9a/0h0+gEHk81zN2FxJ7xqTHBTxh8KDZ/oF2pfym6I5qm8lrxKVhFMc2vNfz73CHTYWQse0YqzNZ8OOsEEzaDdwNxzPnuUayTXKnw/ZLedlDKSp7wEZ5s/fBQNSROSkSHHd4EZFIyGBGPaO2XODSHtuJS2ORmQDiIzT21tGdYBVjgRWPAD1sOdRJ3RLsdACdxH6jw0ooP96XpIRYlg8fagE+ttTM5B7jL");
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public static float n(float f6, float f7, float f8) {
        return a0.a(f7, f6, f8, f6);
    }

    public static float o(float f6, float f7, float f8) {
        if (f8 <= f6) {
            return 0.0f;
        }
        if (f8 >= f7) {
            return 1.0f;
        }
        float f9 = (f8 - f6) / (f7 - f6);
        return AbstractC1854a.j(f9, 2.0f, 3.0f, f9 * f9);
    }
}
