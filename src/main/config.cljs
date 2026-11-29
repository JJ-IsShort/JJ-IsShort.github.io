(ns config
  (:require
   [clojure.string :as s]
   [styling]
   [graphics]
   [projects.index :refer [project-pages]]
   [routing]
   [config-utils :as utils]))

(declare page-names)

(def site-definition
  [{:Main_Page {:render (fn [state store]
                          (utils/panel-container
                           (utils/panel "About Me"
                                        [[[:div {:class [:flex :flex-row]}
                                           [:div {:class [:size-100 :p-2]}]
                                           (into [:div {:class [:h-100 :w-150 :p-2 :pl-2]}]
                                                 (into (utils/text->divs "Hiya! My name is JJ. I'm a 20 y/o computer science and electrical and computer engineering student at Worcester Polytechnic Institute. I'm doing a BS/MS in CS and a BS in ECE. I'm interested in hardware design as well as really low level software. I use any and all pronouns.
                                                                          More specifically I like:")
                                                       [[:ul {:class [:list-disc :my-2 :pl-6]}
                                                         [:li "Async circuit design"]
                                                         [:li "RISC V Core design"]
                                                         [:li "Algorithmic music creation, including sample by sample creation"]
                                                         [:li "Graphics programming"]]]))]]])
                           (utils/panel "Why?"
                                        [[(into [:div {:class [:w-222]}]
                                                (utils/text->divs "This site was designed mainly as a resume and projects site for myself. I will probably put more in depth stuff about my projects here and will fill out the main page in the future. In the mean time, feel free to check out the other pages by clicking the top right button."))]])))}}
   {:About {:render (fn [state store] [:div "This site was written in ClojureScript!"])}}
   {:Projects {:render (fn [state store]
                         (let [page-args (:location/path (:selected-page state))]
                           (if-not page-args
                             (utils/panel-container
                              (utils/panel "Projects_List"
                                           [[[:div "[*] - Done, linked"]
                                             [:div "[U] - Done, not written up"]
                                             [:div "[W] - Work in progress"]
                                             [:div "[A] - Abandoned"]
                                             [:div "[ ] - Unplanned"]
                                             [:button {:on {:click #(routing/jump-to "#/Projects/project-directory" page-names store)}
                                                       :class [:font-bold :underline]} "Click For Extended Project Directory"]]])
                                            ; [(into [:div {:class [:w-222]}]
                                            ;        (utils/text->divs "╭ [A] Ray tracing first game engine (Pizza Box Engine)
                                            ;               ╰ [W] The rest of my projects lol. I need to populate this and it will be a lot of work"))]])
                              (utils/panel "Pizza_Box_Engine.cpp [A]"
                                           [[(into [:div {:class [:w-222]}]
                                                   (utils/text->divs "This was an attempt to make a ray tracing first game engine, with optimizations that only fully ray traced (as in VK_KHR_ray_tracing_pipeline instead of VK_KHR_ray_query in a fragment shader) rendering can provide.

                                                      I wanted to try to make a game engine for a while, and wanted to make a GPU-accelerated ray traced renderer for a while, and decided to combine the two. I realized that OpenGL did not have the required APIs to do hardware accelerated ray tracing, so I learnt Vulkan. I chose Vulkan and not DirectX for the cross platform nature, which would go on to be useful as I switched to Linux shortly after starting this project. I decided to do this in C++ because all the Vulkan examples and tutorials were in C++. I did not have enough graphics experience to use any other language or the best taste in languages. I also wanted to learn C++ because I had only ever did a small amount of C++ before and wanted to make a full complex project using it."))]
                                            [(into [:div {:class [:w-222]}]
                                                   (utils/text->divs "Eventually I did abandon it. I had started the project with not as much understanding of C++ as I should've and the technical debt from bad decisions the start of the project started becoming too annoying to continue working on it. C++ was a bad language to pick. I now know that C++ is just in general a bad language in my personal opinion. I also now know far more about graphics programming and now know that I made a few small mistakes that really would've caused problems in the future. I got as far as rendering one triangle using GPU accelerated ray tracing onto a Dear ImGUI utils/panel as well as having a component system and a basic inspector."))]])
                              (utils/panel "Random Shader [*]"
                                           [[(into [:div {:class [:w-222]}]
                                                   (utils/text->divs "For a class I made a tool to edit clojure s-expressions in an in-browser editor. Using it the user can program a Context Free Grammar that will be used to randomly generate a wgsl shader and render it with webgpu. I am not the most happy with the resulting editor. I have a list of changes that it would benefit from. The main one being avoiding the ability to write \"Syntactically correct but not semantically correct\" s-expressions that can't be used properly to generate a shader."))]
                                            [[:div {:on {:click (fn [] (routing/jump-to "#/Projects/random-shader" page-names store))}}
                                              "Press to Access"]]]))
                            (if-let [project-page (first (filter #(= (:id %) (keyword page-args)) project-pages))]
                               ((:render (:callbacks project-page)) state store)
                               [:div {:class [:flex :justify-center]}
                                [:div {:class [:flex :flex-col
                                               :gap-4 :w-fit]}
                                 [:div {:class [:text-xl :font-black]} "Project Directory"]
                                 (into [:ul {:class [:list-disc]}]
                                       (map (fn [proj-page] [:li
                                                             [:div {:on {:click (fn [e]
                                                                                  (routing/jump-to (str "#/Projects/" (name (:id proj-page))) page-names store))}}
                                                              (:name proj-page)]]) project-pages))]]))))
               :post-render (fn [state store]
                              (when-let [page-args (:location/path (:selected-page state))]
                                (when-let [project-page (first (filter #(= (:id %) (keyword page-args)) project-pages))]
                                  ((:post-render (:callbacks project-page)) state store))))}}
   {:Resume {:render
             (fn [state store]
               [:div {:class [:flex-row :justify-center "text-[0.775rem]"]}
                [:div {:class [:flex :justify-center]}
                 [:span {:class [:text-3xl :font-bold]} "Jai Steinmetz"]]
                [:div {:class [:flex :justify-center]}
                 [:div {:class [:flex-col]}
                  [:a {:href "https://github.com/JJ-IsShort"} "JJ-IsShort"]
                  [:span {:class [:font-bold]} " | "]
                  [:a {:href "https://jj-isshort.github.io/"} "https://jj-isshort.github.io/"]]]
                ;; [:div {:class [:flex :justify-center]}
                ;;  [:div {:class [:flex-col :font-light]}
                ;;   [:span "Github"]
                ;;   [:span {:class [:font-bold]} " | "]
                ;;   [:span "Personal Website"]]]
                [:div {:class [:flex :justify-center]}
                 [:div {:class [:flex-col]}
                  [:span "jsteinmetz@wpi.edu"]
                  [:span {:class [:font-bold]} " | "]
                  [:span "Worcester, MA"]]]
                ;; [:div {:class [:flex :justify-center]}
                ;;  [:div {:class [:flex-col :font-light]}
                ;;   [:span "Email"]
                ;;   [:span {:class [:font-bold]} " | "]
                ;;   [:span "Home"]]]
                [:div {:class [:flex :justify-center]}
                 (let [bullet (fn [depth content]
                                (let [bullets ["•" "‣"]]
                                  [:div {:class [:flex-row :flex]}
                                   [:pre (str (apply str (repeat (- depth 1) "   "))
                                              (nth bullets (- depth 1))
                                              "   ")]
                                   (if (string? content) [:span content] content)]))]
                   [:div {:class [:flex :flex-col :font-light (when (get state :show_header true) :mx-30)]}
                    [:span {:class [:font-medium]} "Education"]
                    (bullet 1 "Junior at Worcester Polytechnic Institute (Expected graduation date: May 2028)")
                    (bullet 1 "Currently pursuing a Bachelor of Science in Computer Science and Masters in Electrical Engineering")
                    (bullet 1 "GPA: 3.7 | Taking both undergraduate and graduate-level Computer Science courses")
                    [:span {:class [:font-medium]} "Technical Skills"]
                    (bullet 1 "Language Experience")
                    (bullet 2 "Proficient: C, ClojureScript, English, French, GLSL, WGSL, Zig")
                    (bullet 2 "Familiar: German, Haskell, Rust, SpinalHDL, Unity C#, Verilog, X86_64 Assembly")
                    (bullet 2 "Basic skill: C++, JavaScript/HTML/CSS, RISC V Assembly, Uiua")
                    (bullet 1 "Tools: Docker, Git, Linux, MITMProxy, NixOS, Vulkan")
                    [:span {:class [:font-medium]} "Projects"]
                    (bullet 1 "Pizza Box Engine")
                    (bullet 2 "A raytracing first game engine inspired by the Archean game engine.")
                    (bullet 2 [:span "Used it to teach me how to use the Vulkan API and C++. Also to get into lower level programming than Unity C#."]) ; [:br] "I have learnt much more about performant low level programming since then. Please don't judge me on that code."])
                    (bullet 1 "Personal Website")
                    (bullet 2 "Written fully in ClojureScript. CSS handled through Tailwind CSS. HTML handled through replicant.")
                    (bullet 2 "Hosts this resume with more details as well as my personal blog.")
                    (bullet 1 "Multi-threaded Raytracer")
                    (bullet 2 "In-class project. I was given a single threaded raytracer in C and used POSIX threads to distribute the work across CPU cores.")
                    (bullet 2 "Double buffering to overlap IO and frame rendering. Multithreaded physics and frame rendering with a queue and semaphores.")
                    (bullet 2 "Focused on using operating system primitives to multithread an existing codebase.")
                    (bullet 1 "Cybersecurity Class")
                    (bullet 2 "Took part in a graduate level cybersecurity class at WPI. CS 557. The class went as far as kernel exploitation.")
                    (bullet 2 "We were given CTFs that taught us stack exploitation, executing arbitrary asm, rop, heap exploitation, and a few more topics.")
                    (bullet 1 "RateMyPlanner")
                    (bullet 2 "This was a project for a hackathon. My team made a chrome and firefox extension that showed information about professor ratings on the website we use for course planning.")
                    (bullet 2 "We won the Community Prize for GoatHacks2025 on our first hackathon.")
                    [:span {:class [:font-medium]} "Work Experience"]
                    (bullet 1 "Teaching Assistant at Kodai International School")
                    (bullet 2 "Worked in the Computer Science and Engineering department as a full time teaching assistant.")
                    (bullet 2 "When a teacher was sick or couldn't make it to class, I made sure the students got their work done.")
                    (bullet 2 "Designed a small 3-degree-of-freedom robotic arm with an IK-based control scheme controlled by an Arduino.")])]
                (when (get state :show_header true)
                  [:div {:class ["w-[40%]" :h-6 :flex :justify-center (styling/color-tag "bg" :highlight) :rounded-lg :mx-auto :my-4
                                 "hover:bg-[color-mix(in_hsl,var(--color-highlight)_50%,_transparent_50%)]"]
                         :on {:click #(do
                                        (swap! store assoc :show_header false)
                                        (js/print)
                                        (swap! store assoc :show_header true))}}
                   [:span {:class [(styling/color-tag "text" :base)]} "Print"]])])
             :post-render (fn [state store] ())}}])

(def page-names (doall (for [page config/site-definition] (s/replace (name (nth (keys page) 0))
                                                                     #"_" " "))))

(defn get-page-def [page func]
  (let [pageline (some #(get % (keyword (s/replace page #" " "_"))) site-definition)]
    (get pageline func)))
