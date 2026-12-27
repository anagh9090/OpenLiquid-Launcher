.class public final Lk2/h;
.super Lk2/o;
.source "SourceFile"


# instance fields
.field public final synthetic o:I

.field public final synthetic p:Ljava/lang/String;

.field public final synthetic q:Ljava/lang/String;

.field public final synthetic r:Landroid/os/Bundle;

.field public final synthetic s:Lk2/r;


# direct methods
.method public synthetic constructor <init>(Lk2/r;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;I)V
    .locals 0

    .line 1
    iput p5, p0, Lk2/h;->o:I

    iput-object p1, p0, Lk2/h;->s:Lk2/r;

    iput-object p2, p0, Lk2/h;->p:Ljava/lang/String;

    iput-object p3, p0, Lk2/h;->q:Ljava/lang/String;

    iput-object p4, p0, Lk2/h;->r:Landroid/os/Bundle;

    const/4 p2, 0x1

    invoke-direct {p0, p1, p2}, Lk2/o;-><init>(Lk2/r;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 7

    .line 1
    iget v0, p0, Lk2/h;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lk2/o;->k:J

    .line 7
    .line 8
    iget-object v2, p0, Lk2/h;->s:Lk2/r;

    .line 9
    .line 10
    iget-object v2, v2, Lk2/r;->h:Lk2/e;

    .line 11
    .line 12
    invoke-static {v2}, LW1/w;->e(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lk2/h;->p:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v4, p0, Lk2/h;->q:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v5, p0, Lk2/h;->r:Landroid/os/Bundle;

    .line 20
    .line 21
    check-cast v2, Lk2/c;

    .line 22
    .line 23
    invoke-virtual {v2}, Lk2/c;->O()Landroid/os/Parcel;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {v6, v3}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v6, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v6, v5}, Lk2/a;->a(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-virtual {v6, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v6, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x2

    .line 47
    invoke-virtual {v2, v6, v0}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_0
    iget-object v0, p0, Lk2/h;->s:Lk2/r;

    .line 52
    .line 53
    iget-object v0, v0, Lk2/r;->h:Lk2/e;

    .line 54
    .line 55
    invoke-static {v0}, LW1/w;->e(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lk2/h;->p:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v2, p0, Lk2/h;->q:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v3, p0, Lk2/h;->r:Landroid/os/Bundle;

    .line 63
    .line 64
    check-cast v0, Lk2/c;

    .line 65
    .line 66
    invoke-virtual {v0}, Lk2/c;->O()Landroid/os/Parcel;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v4, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {v4, v3}, Lk2/a;->a(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 77
    .line 78
    .line 79
    const/16 v1, 0x9

    .line 80
    .line 81
    invoke-virtual {v0, v4, v1}, Lk2/c;->Q(Landroid/os/Parcel;I)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
