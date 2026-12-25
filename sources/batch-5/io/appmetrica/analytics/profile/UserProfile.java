package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.fo;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class UserProfile {
    private final List a;

    public static class Builder {
        private final LinkedList a;

        /* synthetic */ Builder(int i8) {
            this();
        }

        private Builder() {
            this.a = new LinkedList();
        }

        public Builder apply(UserProfileUpdate<? extends fo> userProfileUpdate) {
            this.a.add(userProfileUpdate);
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this.a, 0);
        }
    }

    /* synthetic */ UserProfile(LinkedList linkedList, int i8) {
        this(linkedList);
    }

    private UserProfile(LinkedList linkedList) {
        this.a = CollectionUtils.unmodifiableListCopy(linkedList);
    }

    public static Builder newBuilder() {
        return new Builder(0);
    }

    public List<UserProfileUpdate<? extends fo>> getUserProfileUpdates() {
        return this.a;
    }
}
