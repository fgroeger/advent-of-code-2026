private const val DEMO_INPUT = "vrvbvg"

private const val INPUT = "bvboobvrobrovvvyvrorovrobrooyvvyboorbybbyrrorvoorobboryorbyrvvvbovvboovvrobrovooyrvbvboorrvvyybvvrobyroyrrvvvorobororrrobvyovobyryrroovvorobooyororoyoooryrbvobroyyoovorrbroryryoyvbvoryvvovvoovoryooorbvorryoovvvovoooyoyrvoyybvoboooorrrbrborrrrroyoooryvorryyvrvrovvvorovorvorrrrroyroyobvvvobryyovyyrrbyrbyorrrooyryyoovobbrrooovorovvbbbrrboovybvyoyrrorobobvrbvoorroyoorrvrrrvrvrooroorvvrobvvoobvvoovyvyyorrobvrovyroovovovrorvvorbvovbrovvrorovoryvvoorvovrrovbvbbyvbrborrrborbvrbrorvovrrbrvrvrvoorbbvrobvobvoroorrooorbrovoobooybobvvbyyrvovvrvrvoovoroobrrrryovrooyrvvrryrvrrrovovoborvyvbooooooryroybryrovvyobrboboorvryyvbobvrrrooroovbybbvorobboooryobvorovroorrvroyobvvoovobooooroyoyovrboobovrvybyrroryoryyyooovvyoovrrroyovvobvobvrvbvbbvbvvroyboororooyrvvorrvyybyrorovyrvooorrovbovybboovrboovvvrvborrorvvrorobvrboybovvoobvvoovyryryyyorvrvovvbrvovbvybbvvvbrvvovvvorbbrorrryvrbooyybyoovrvbyvboovorvbborvoobvoovrrvrvrrbrvbbovryrbvvooovroorovroyborbrrorvyvrrbbrbvvrrvyobryovrbyvrrrooo"

private const val waypointPattern = "roygbv"

private fun calculate(input: String, rearrangeInput: Boolean): Int {
    var travelDistance = 0
    var currentSignal: Char = 'r'
    val mutableInput = input.toMutableList()

    while (mutableInput.isNotEmpty()) {
        val nextWaypoints = waypointPattern.repeat(2).dropWhile { it != currentSignal }.drop(1)
        println("Current signal: $currentSignal, Next waypoints: $nextWaypoints")

        val nexWaypointIndices = mutableInput.map { input -> Pair(input, nextWaypoints.indexOfFirst { it == input }) }
        println("Next waypoint indices: $nexWaypointIndices")

        val nextWaypointIndexPair = if (rearrangeInput) {
             nexWaypointIndices.maxByOrNull { it.second } ?: break
        } else {
            nexWaypointIndices.first()
        }
        println("Next waypoint index pair: $nextWaypointIndexPair")

        travelDistance += nextWaypointIndexPair.second + 1
        if (rearrangeInput) {
            mutableInput.remove(nextWaypointIndexPair.first)
        } else {
            mutableInput.removeAt(0)
        }
        currentSignal = nextWaypointIndexPair.first
    }

    return travelDistance
}

fun main() {
    println("Default travel distance: ${calculate(INPUT, rearrangeInput = false)}")
    println("Optimized travel distance: ${calculate(INPUT, rearrangeInput = true)}")
}