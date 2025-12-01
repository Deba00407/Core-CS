#include <bits/stdc++.h>
using namespace std;

class Twitter {
private:
    // Definitions of the linked list structs

    struct Follow {
        int userId;
        Follow* next;

        Follow(int id) : userId(id), next(NULL) {};
    };

    struct User {
        int userId;
        User* next;
        User* prev;

        Follow* followings; // to keep track of the followers whom the current
                            // user follows

        User() : userId(0), next(NULL), prev(NULL), followings(NULL) {};
        User(int id) : userId(id), next(NULL), prev(NULL), followings(NULL) {};
        User(User* nextNode, User* prevNode)
            : next(nextNode), prev(prevNode) {};

        // Add a new follow
        void addNewFollow(int newFollowID) {
            if (followings == NULL) {
                followings = new Follow(newFollowID);
            } else {
                Follow* temp = followings;
                while (temp) {
                    if (temp->userId == newFollowID)
                        return; // already following
                    temp = temp->next;
                }
                
                // add new follow
                Follow* newFollow = new Follow(newFollowID);
                newFollow->next = followings;
                followings = newFollow;
            }
        }

        // Remove a follow
        void removeFollow(int id) {
            if (followings == NULL)
                return;

            // case 1 -> head is the unfollowing member
            if (followings->userId == id) {
                Follow* unfollow = followings;
                followings = followings->next;
                delete (unfollow);
            }

            else {
                Follow* temp = followings;
                while (temp->next && temp->next->userId != id) {
                    temp = temp->next;
                }
                if (temp->next) {
                    Follow* rem = temp->next;
                    temp->next = temp->next->next;
                    delete rem; // remove the member from memory
                }
            }
        }
    };

    struct Tweet {
        int userId;
        int tweetId;

        Tweet* next;
        Tweet* prev;

        Tweet() : userId(0), tweetId(0), next(NULL), prev(NULL) {};
        Tweet(int user, int tweet) : userId(user), tweetId(tweet) {};
    };

    User* getUser(int id) {
        User* temp = users;
        while (temp != NULL) {
            if (temp->userId == id)
                return temp;
            temp = temp->next;
        }

        return NULL;
    }

    vector<int> getFollowingsList(Follow* follows) {
        if (follows == NULL)
            return {};

        vector<int> list;
        Follow* temp = follows;
        while (temp != NULL) {
            list.push_back(temp->userId);
            temp = temp->next;
        }

        return list;
    }

    User* registerNewUser(int userId){
    	User* user = getUser(userId);
    	if(user == NULL){
    		user = new User(userId);
    	}

    	// insert into the users list
    	if(users == NULL){
    		users = user;
    	}else{
    		User* temp = users;
            while (temp->next != NULL)
                temp = temp->next;

            temp->next = user; // insert new user at the end
    	}

    	return user;
    }

public:
    Tweet* tweets; // to store all the tweets
    User* users;   // to store all registered users

    Twitter() : tweets(NULL), users(NULL) {};

    void postTweet(int userId, int tweetId) {
    	User* user = getUser(userId);

    	if(user == NULL){
    		user = registerNewUser(userId);
    	}

        Tweet* newTweet = new Tweet(userId, tweetId);
        newTweet->next = tweets;
        tweets = newTweet; // each time the latest tweet at the beginning
    }

    vector<int> getNewsFeed(int userId) {
        vector<int> feed;
        User* user = getUser(userId);
        int cnt = 0;

        if (user == NULL)
            return feed;

        vector<int> followingList = getFollowingsList(user->followings);
        followingList.push_back(userId); // also include posts from the current user in feed

        Tweet* temp = tweets;
        while (temp) {
            if (find(followingList.begin(), followingList.end(),
                     temp->userId) != followingList.end()) {
                feed.push_back(temp->tweetId);
                cnt++;
            }
            if (cnt == 10)
                break;
            temp = temp->next;
        }

        return feed;
    }

    void follow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return; // don't allow self follow

        User* user = getUser(followerId);
        if (user == NULL) {
            user = registerNewUser(followerId); // create new user if not already available
        }

        user->addNewFollow(followeeId);
    }


    void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId)
            return; // don't allow self un-follow

        User* user = getUser(followerId);
        if (user) user->removeFollow(followeeId);
    }
};

int main(void){
    ios::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    return 0;
}