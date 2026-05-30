#platformBasedDevelopment #events 
## Definition
> Recipes for solving common software problems

- "*Solve once, apply many times*"
- Code is easier to update
- Common language between developers

**Design patterns are the "blueprints" for how to implement [[Events]] cleanly and reliably.**

## Important patterns

### Observer Pattern
> One to many relationship, when one changes, it notifies to the other events watching it

- Observable: Holds list of observers and notifies them
- Observer: Receives updates

#### Example
1. Weather Station (the "Observable")
	1. Keeps a list of subscribers: Your phone, TV, Website, Radio
	2. All subscribed to weather updates

2. When temperature changes
	1. Station notifies ALL subscribers at once!

No need for each device to constantly ask "Any updates?"

### The Pub-Sub Pattern
> No direct interaction, an intermediary

- Publisher: send messages to channel
- Subscriber: listen to channels they like
- Channel: Sits in the middle, receives and delivers message

#### Example
1. YouTuber (Publisher)
	1. Uploads video to "Tech Reviews" channel

2. YouTube Channel/Broker
	1. Distributes to all subscribers: Your Phone, Laptop, Smart TV
	2. All subscribed to "Tech Reviews"

- YouTuber doesn't know who's watching
- You don't need to know how YouTube delivers it
- New devices can subscribe anytime without changing the video