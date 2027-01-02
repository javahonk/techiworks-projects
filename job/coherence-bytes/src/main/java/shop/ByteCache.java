package shop;

import com.tangosol.io.Serializer;
import com.tangosol.net.Coherence;
import com.tangosol.net.NamedCache;
import com.tangosol.net.Session;
import com.tangosol.util.Binary;
import com.tangosol.util.ExternalizableHelper;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/** Byte arrays as values and as keys of a Coherence cache. */
public class ByteCache {

    public static void main(String[] args) {
        try (Coherence coherence = Coherence.clusterMember().start().join()) {
            Session session = coherence.getSession();
            values(session.getCache("photos"));
            objectToBytes(session.getCache("people"));
            keys(session, "dist-photos");
            keys(session, "near-photos");
            keys(session, "repl-photos");
            binaryKey(session, "dist-binary");
            changed(session, "photos");
            changed(session, "dist-photos");
            changed(session, "near-photos");
            changed(session, "repl-photos");
        }
        System.exit(0);
    }

    private static void values(NamedCache<String, byte[]> photos) {
        byte[] photo = new byte[1_000_000];
        Arrays.fill(photo, (byte) 7);
        photos.put("bell.jpg", photo);

        byte[] back = photos.get("bell.jpg");
        System.out.println("length " + back.length);
        System.out.println("equals()        " + back.equals(photo));
        System.out.println("Arrays.equals() " + Arrays.equals(back, photo));

        Serializer serializer = photos.getCacheService().getSerializer();
        int stored = ExternalizableHelper.toBinary(photo, serializer).length();
        System.out.println("stored with " + (stored - photo.length) + " extra bytes");
        System.out.println("replace(old, new) "
                + photos.replace("bell.jpg", photo.clone(), new byte[] {1}));
    }

    private static void objectToBytes(NamedCache<String, byte[]> people) {
        Person ann = new Person("Ann Miller", LocalDate.of(1990, 5, 17), "07302");
        Serializer serializer = people.getCacheService().getSerializer();

        byte[] bytes = ExternalizableHelper.toBinary(ann, serializer).toByteArray();
        people.put("ann", bytes);

        Binary read = new Binary(people.get("ann"));
        Person again = ExternalizableHelper.fromBinary(read, serializer);
        System.out.println(bytes.length + " bytes, back as " + again);
    }

    private static void keys(Session session, String name) {
        NamedCache<byte[], String> cache = session.getCache(name + "-by-hash");
        cache.put(new byte[] {1, 2, 3}, "bell");
        byte[] sameBytes = {1, 2, 3};
        System.out.println(name + ": get " + cache.get(sameBytes)
                + ", again " + cache.get(new byte[] {1, 2, 3})
                + ", containsKey " + cache.containsKey(sameBytes)
                + ", size " + cache.size()
                + ", getAll().get() " + cache.getAll(List.of(sameBytes)).get(new byte[] {1, 2, 3}));
    }

    private static void binaryKey(Session session, String name) {
        NamedCache<Binary, String> cache = session.getCache(name);
        cache.put(new Binary(new byte[] {1, 2, 3}), "bell");
        Binary key = new Binary(new byte[] {1, 2, 3});
        Map<Binary, String> found = cache.getAll(List.of(key));
        System.out.println(name + " with Binary keys: get " + cache.get(key)
                + ", getAll().get() " + found.get(new Binary(new byte[] {1, 2, 3})));
    }

    private static void changed(Session session, String name) {
        NamedCache<String, byte[]> cache = session.getCache(name + "-changed");
        cache.put("a", new byte[] {1, 2, 3});
        cache.get("a");
        cache.get("a")[0] = 99;
        System.out.println(name + ": after changing the array I got, the cache has "
                + Arrays.toString(cache.get("a")));
    }
}
