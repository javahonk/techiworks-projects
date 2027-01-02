Byte arrays in an Oracle Coherence cache

What you need: JDK 21 or newer and Maven 3.9. Maven loads the free
Community Edition of Coherence.

Start it, in this folder:

    mvn -q compile exec:java

What you see, after some warnings of Coherence:

    length 1000000
    equals()        false
    Arrays.equals() true
    ...

The program starts a cluster with one member on this computer and ends by
itself after about 15 seconds. The line coherence.serialization.allowed in
pom.xml names the class that may be read from the cache. If you put your own
class into the cache, write its full name there.
